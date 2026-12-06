"""
Day 05 — Assignment 5: SQL Execution & Constraint Verification Script
Executes student_course_db.sql in SQLite 3, captures formatted query outputs,
and verifies primary key, foreign key, CHECK, UNIQUE, and transaction behavior.
"""

import os
import sqlite3

BASE_DIR = os.path.dirname(os.path.abspath(__file__))
SQL_PATH = os.path.join(BASE_DIR, "student_course_db.sql")
EVIDENCE_DIR = os.path.join(BASE_DIR, "evidence")
OUTPUT_PATH = os.path.join(EVIDENCE_DIR, "query-outputs.txt")


def format_table(cursor, rows):
    headers = [desc[0] for desc in cursor.description]
    str_rows = [[str(val) if val is not None else "NULL" for val in row] for row in rows]
    widths = [
        max(len(headers[i]), max((len(r[i]) for r in str_rows), default=0))
        for i in range(len(headers))
    ]
    sep = "+-" + "-+-".join("-" * w for w in widths) + "-+"
    header_line = "| " + " | ".join(headers[i].ljust(widths[i]) for i in range(len(headers))) + " |"
    lines = [sep, header_line, sep]
    for r in str_rows:
        lines.append("| " + " | ".join(r[i].ljust(widths[i]) for i in range(len(headers))) + " |")
    lines.append(sep)
    return "\n".join(lines)


def main():
    os.makedirs(EVIDENCE_DIR, exist_ok=True)
    with open(SQL_PATH, "r", encoding="utf-8") as f:
        sql_script = f.read()

    conn = sqlite3.connect(":memory:")
    conn.isolation_level = None  # Explicit transaction control (BEGIN/COMMIT/ROLLBACK)
    cur = conn.cursor()

    output_sections = []

    def run_and_capture(title, query):
        cur.execute(query)
        rows = cur.fetchall()
        table = format_table(cur, rows)
        section = f"=== {title} ({len(rows)} row(s)) ===\n{table}\n"
        output_sections.append(section)
        return rows

    # Execute DDL + Seed Inserts first, then run queries in script order (before COMMIT)
    statements = [s.strip() for s in sql_script.split(";") if s.strip()]
    tx_started = False
    tx_statements = []
    for stmt in statements:
        lines = [ln for ln in stmt.splitlines() if not ln.strip().startswith("--")]
        clean_stmt = "\n".join(lines).strip()
        if not clean_stmt:
            continue
        if clean_stmt.upper().startswith("BEGIN TRANSACTION"):
            tx_started = True
        if tx_started:
            tx_statements.append(clean_stmt)
            continue
        if clean_stmt.upper().startswith("SELECT"):
            continue
        cur.execute(clean_stmt)

    # Run and capture Queries 3, 4a, 4b, 5 (before COMMIT adds enrollment 19)
    q3_rows = run_and_capture(
        "Query 3: SELECT with WHERE, IN, BETWEEN, and LIKE",
        """SELECT student_id, full_name, department, cgpa
           FROM Student
           WHERE department IN ('Computer Science', 'Information Tech')
             AND cgpa BETWEEN 7.50 AND 9.50
             AND full_name LIKE '%a%'
           ORDER BY cgpa DESC"""
    )
    assert len(q3_rows) >= 1, "Query 3 should return matching students"

    q4a_rows = run_and_capture(
        "Query 4a: INNER JOIN (Enrolled Students & Courses)",
        """SELECT s.student_id, s.full_name, c.course_code, c.course_name, e.marks
           FROM Enrollment e
           INNER JOIN Student s ON e.student_id = s.student_id
           INNER JOIN Course c  ON e.course_id  = c.course_id
           ORDER BY s.student_id, c.course_code"""
    )
    assert len(q4a_rows) == 18, f"Expected 18 seed enrollments, got {len(q4a_rows)}"

    q4b_rows = run_and_capture(
        "Query 4b: LEFT JOIN (All Students Including Unenrolled Student 111)",
        """SELECT s.student_id, s.full_name, c.course_code, e.marks
           FROM Student s
           LEFT JOIN Enrollment e ON s.student_id = e.student_id
           LEFT JOIN Course c     ON e.course_id  = c.course_id
           ORDER BY s.student_id"""
    )
    assert len(q4b_rows) == 19, "LEFT JOIN must include all 18 enrollments + 1 unenrolled student"

    q5_rows = run_and_capture(
        "Query 5: Course-wise Report (GROUP BY, HAVING, COUNT, AVG)",
        """SELECT c.course_code,
                  c.course_name,
                  COUNT(e.student_id)    AS enrolled_students,
                  ROUND(AVG(e.marks), 2) AS average_marks
           FROM Course c
           INNER JOIN Enrollment e ON c.course_id = e.course_id
           GROUP BY c.course_id, c.course_code, c.course_name
           HAVING COUNT(e.student_id) >= 2
           ORDER BY average_marks DESC"""
    )
    assert len(q5_rows) == 5, f"Expected 5 courses with >= 2 students, got {len(q5_rows)}"

    # Now execute Transaction COMMIT and ROLLBACK statements
    for tx_stmt in tx_statements:
        if tx_stmt.upper().startswith("SELECT"):
            continue
        cur.execute(tx_stmt)

    commit_rows = run_and_capture(
        "Query 6a: Verify Transaction COMMIT (Enrollment 19 persisted)",
        "SELECT enrollment_id, student_id, course_id, marks FROM Enrollment WHERE enrollment_id = 19"
    )
    assert len(commit_rows) == 1 and commit_rows[0][1] == 111, "COMMIT should persist enrollment 19"

    rollback_rows = run_and_capture(
        "Query 6b: Verify Transaction ROLLBACK (Student 101 CGPA unchanged at 8.85)",
        "SELECT student_id, full_name, cgpa FROM Student WHERE student_id = 101"
    )
    assert rollback_rows[0][2] == 8.85, f"ROLLBACK should preserve CGPA 8.85, got {rollback_rows[0][2]}"

    # Constraint & Invalid-Input Verification
    constraint_checks = []

    try:
        cur.execute(
            "INSERT INTO Enrollment (enrollment_id, student_id, course_id, marks, enrolled_date) "
            "VALUES (99, 999, 201, 75.0, '2025-08-21')"
        )
        raise AssertionError("Foreign key violation should have failed!")
    except sqlite3.IntegrityError as exc:
        constraint_checks.append(f"[PASS] Foreign key rejected invalid student_id=999 ({exc})")

    try:
        cur.execute(
            "INSERT INTO Student (student_id, full_name, email, department, cgpa, enrolled_on) "
            "VALUES (999, 'Bad CGPA', 'bad@hcl.edu', 'CS', 12.5, '2025-08-21')"
        )
        raise AssertionError("CHECK constraint on CGPA should have failed!")
    except sqlite3.IntegrityError as exc:
        constraint_checks.append(f"[PASS] CHECK constraint rejected cgpa=12.5 ({exc})")

    try:
        cur.execute(
            "INSERT INTO Enrollment (enrollment_id, student_id, course_id, marks, enrolled_date) "
            "VALUES (100, 101, 201, 90.0, '2025-08-21')"
        )
        raise AssertionError("UNIQUE (student_id, course_id) should have failed!")
    except sqlite3.IntegrityError as exc:
        constraint_checks.append(f"[PASS] UNIQUE constraint rejected duplicate enrollment ({exc})")

    output_sections.append("=== Constraint & Negative Tests ===\n" + "\n".join(constraint_checks) + "\n")

    full_output = "\n".join(output_sections)
    with open(OUTPUT_PATH, "w", encoding="utf-8") as f:
        f.write(full_output)

    print(full_output)
    conn.close()


if __name__ == "__main__":
    main()
