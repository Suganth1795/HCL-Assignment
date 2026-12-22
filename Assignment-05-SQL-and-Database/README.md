# Day 05 — Assignment 5: SQL and Database

## 1. Assignment Title
**Assignment 5 — SQL and Database Design, Joins, Aggregations & Transactions**

## 2. Objective
Design a normalized relational schema (`Student`, `Course`, `Enrollment`) with primary and foreign keys, populate sample records, write filtering/join/aggregation queries, and demonstrate `COMMIT` and `ROLLBACK` transactions in a real SQL database.

## 3. Original Problem Statement
1. Design `Student`, `Course`, and `Enrollment` tables with primary keys and foreign-key relationships.
2. Insert at least ten student records and five course records.
3. Write `SELECT` queries using `WHERE`, `IN`, `BETWEEN`, and `LIKE`.
4. Write `INNER JOIN` and `LEFT JOIN` queries to display student-course information.
5. Use `GROUP BY`, `HAVING`, `COUNT`, and `AVG` to produce a course-wise report.
6. Demonstrate a transaction using `COMMIT` and `ROLLBACK` in a test database.

*Submission:* Submit SQL script, schema diagram, query outputs, and brief explanations of normalization and transaction behavior.

## 4. Concepts Covered
- **DDL & Constraints:** `PRIMARY KEY`, `FOREIGN KEY ... ON DELETE CASCADE`, `UNIQUE`, `NOT NULL`, `CHECK`.
- **Filtering:** `WHERE`, `IN`, `BETWEEN`, `LIKE`, `ORDER BY`.
- **Joins:** `INNER JOIN` (matching rows only) vs `LEFT JOIN` (all students, including unenrolled students with `NULL`).
- **Aggregations:** `GROUP BY`, `HAVING`, `COUNT`, `AVG`, `ROUND`.
- **Transactions (ACID):** `BEGIN TRANSACTION`, `COMMIT`, `ROLLBACK`.

## 5. Technologies Used
- **Database Engine:** SQLite `3.42.0` (`PRAGMA foreign_keys = ON`)
- **Verification Runner:** Python `3.12.6` (`sqlite3` standard library)

## 6. Folder Structure
```text
Day-05-SQL-Database/
├── README.md
├── schema-and-theory.md
├── student_course_db.sql
├── verify_sql.py
└── evidence/
    └── query-outputs.txt
```

## 7. Implementation Details
- **[`student_course_db.sql`](student_course_db.sql):** Complete SQL script creating `Student`, `Course`, and `Enrollment` tables, inserting **12 students**, **6 courses**, and **18 initial enrollments**, running all required `SELECT`/`JOIN`/`GROUP BY` queries, and executing `COMMIT` and `ROLLBACK` transactions.
- **[`verify_sql.py`](verify_sql.py):** Executes `student_course_db.sql` in SQLite 3, captures formatted query tables into [`evidence/query-outputs.txt`](evidence/query-outputs.txt), and asserts `FOREIGN KEY`, `CHECK`, and `UNIQUE` constraint enforcement.
- **[`schema-and-theory.md`](schema-and-theory.md):** Contains the Mermaid ER diagram, 1NF–3NF normalization notes, and transaction behavior explanation.

## 8. How to Execute the Project
From inside `Day-05-SQL-Database/`:

```powershell
python verify_sql.py
```

Or run directly with the SQLite CLI:

```powershell
sqlite3 test.db ".read student_course_db.sql"
```

## 9. Sample Input and Output
- **Query 3 (`WHERE`/`IN`/`BETWEEN`/`LIKE`):** Returns 6 CS/IT students with CGPA between `7.50` and `9.50` whose name contains `'a'`.
- **Query 4a (`INNER JOIN`):** Returns 18 enrolled student-course rows.
- **Query 4b (`LEFT JOIN`):** Returns 19 rows, including Student `111` (`Arjun Reddy`) with `NULL` course/marks.
- **Query 5 (`GROUP BY`/`HAVING`/`COUNT`/`AVG`):** Returns 5 courses with `>= 2` enrolled students, led by `CS101` (`89.38` average).
- **Query 6 (`COMMIT` & `ROLLBACK`):** `COMMIT` persisted `enrollment_id = 19`; `ROLLBACK` preserved Student `101`'s CGPA at `8.85`.

See full formatted tables in [`evidence/query-outputs.txt`](evidence/query-outputs.txt).

## 10. Testing Details
`verify_sql.py` validates:
- All normal query row counts and `COMMIT`/`ROLLBACK` state.
- Boundary/unenrolled `LEFT JOIN` behavior (`Arjun Reddy`).
- Negative constraint tests: invalid `student_id = 999` (`FOREIGN KEY`), `cgpa = 12.5` (`CHECK`), and duplicate `(student_id, course_id)` (`UNIQUE`).

## 11. Learning Outcomes
- **Why a junction table (`Enrollment`)?** A many-to-many relationship between `Student` and `Course` cannot be stored cleanly in either table without violating 1NF/2NF.
- **Why `HAVING` vs `WHERE`?** `WHERE` filters individual rows *before* grouping; `HAVING` filters aggregated groups *after* `GROUP BY`.
