-- ============================================================================
-- Day 05 — Assignment 5: SQL and Database
-- Student, Course, and Enrollment Schema, Seed Data, Queries & Transactions
-- Compatible with SQLite 3 (with PRAGMA foreign_keys = ON) and standard SQL
-- ============================================================================

PRAGMA foreign_keys = ON;

DROP TABLE IF EXISTS Enrollment;
DROP TABLE IF EXISTS Course;
DROP TABLE IF EXISTS Student;

-- 1. Table Design with Primary Keys & Foreign Keys
CREATE TABLE Student (
    student_id   INTEGER PRIMARY KEY,
    full_name    VARCHAR(100) NOT NULL,
    email        VARCHAR(120) NOT NULL UNIQUE,
    department   VARCHAR(60)  NOT NULL,
    cgpa         DECIMAL(4,2) NOT NULL CHECK (cgpa >= 0.0 AND cgpa <= 10.0),
    enrolled_on  DATE         NOT NULL
);

CREATE TABLE Course (
    course_id    INTEGER PRIMARY KEY,
    course_code  VARCHAR(20)  NOT NULL UNIQUE,
    course_name  VARCHAR(120) NOT NULL,
    credits      INTEGER      NOT NULL CHECK (credits > 0),
    instructor   VARCHAR(80)  NOT NULL
);

CREATE TABLE Enrollment (
    enrollment_id INTEGER PRIMARY KEY,
    student_id    INTEGER NOT NULL,
    course_id     INTEGER NOT NULL,
    marks         DECIMAL(5,2) CHECK (marks >= 0.0 AND marks <= 100.0),
    enrolled_date DATE NOT NULL,
    FOREIGN KEY (student_id) REFERENCES Student(student_id) ON DELETE CASCADE,
    FOREIGN KEY (course_id)  REFERENCES Course(course_id)  ON DELETE CASCADE,
    UNIQUE (student_id, course_id)
);

-- 2. Seed Data: 12 Students (>= 10) and 6 Courses (>= 5)
INSERT INTO Student (student_id, full_name, email, department, cgpa, enrolled_on) VALUES
    (101, 'Aarav Sharma',    'aarav.sharma@hcl.edu',    'Computer Science', 8.85, '2025-08-01'),
    (102, 'Priya Nair',      'priya.nair@hcl.edu',      'Computer Science', 9.20, '2025-08-01'),
    (103, 'Rohan Verma',     'rohan.verma@hcl.edu',     'Electronics',      6.40, '2025-08-02'),
    (104, 'Sneha Iyer',      'sneha.iyer@hcl.edu',      'Information Tech', 7.90, '2025-08-02'),
    (105, 'Vikram Rao',      'vikram.rao@hcl.edu',      'Mechanical',       5.50, '2025-08-03'),
    (106, 'Ananya Das',      'ananya.das@hcl.edu',      'Computer Science', 8.10, '2025-08-03'),
    (107, 'Karthik Menon',   'karthik.menon@hcl.edu',   'Information Tech', 9.60, '2025-08-04'),
    (108, 'Meera Krishnan',  'meera.krishnan@hcl.edu',  'Electronics',      7.25, '2025-08-04'),
    (109, 'Siddharth Joshi', 'siddharth.joshi@hcl.edu', 'Mechanical',       4.80, '2025-08-05'),
    (110, 'Divya Patel',     'divya.patel@hcl.edu',     'Information Tech', 7.50, '2025-08-05'),
    (111, 'Arjun Reddy',     'arjun.reddy@hcl.edu',     'Electronics',      6.10, '2025-08-06'),
    (112, 'Neha Kulkarni',   'neha.kulkarni@hcl.edu',   'Computer Science', 8.40, '2025-08-06');

INSERT INTO Course (course_id, course_code, course_name, credits, instructor) VALUES
    (201, 'CS101', 'Modern Java Programming',     4, 'Dr. Kavitha Rao'),
    (202, 'CS102', 'Database Management Systems', 4, 'Prof. Arvind Gupta'),
    (203, 'CS103', 'Spring Boot Microservices',   3, 'Dr. Suresh Babu'),
    (204, 'IT201', 'Web Engineering & React',     3, 'Prof. Meenakshi S'),
    (205, 'EC101', 'Embedded Systems Basics',     3, 'Dr. Rajesh Nair'),
    (206, 'CS104', 'Cloud & DevOps Foundations',  2, 'Prof. Vikramjit Sen');

-- Enrollments (Note: Student 111 & Course 206 intentionally have no enrollments for LEFT JOIN demo)
INSERT INTO Enrollment (enrollment_id, student_id, course_id, marks, enrolled_date) VALUES
    (1,  101, 201, 88.50, '2025-08-10'),
    (2,  101, 202, 84.00, '2025-08-10'),
    (3,  102, 201, 95.00, '2025-08-10'),
    (4,  102, 203, 91.00, '2025-08-11'),
    (5,  103, 205, 58.00, '2025-08-11'),
    (6,  104, 202, 79.00, '2025-08-11'),
    (7,  104, 204, 82.00, '2025-08-12'),
    (8,  105, 205, 45.00, '2025-08-12'),
    (9,  106, 201, 76.00, '2025-08-12'),
    (10, 106, 204, 80.50, '2025-08-13'),
    (11, 107, 201, 98.00, '2025-08-13'),
    (12, 107, 202, 94.00, '2025-08-13'),
    (13, 107, 203, 92.50, '2025-08-14'),
    (14, 108, 205, 67.00, '2025-08-14'),
    (15, 109, 205, 41.00, '2025-08-14'),
    (16, 110, 204, 74.00, '2025-08-15'),
    (17, 112, 202, 86.00, '2025-08-15'),
    (18, 112, 203, 83.00, '2025-08-15');

-- 3. SELECT Queries using WHERE, IN, BETWEEN, and LIKE
SELECT student_id, full_name, department, cgpa
FROM Student
WHERE department IN ('Computer Science', 'Information Tech')
  AND cgpa BETWEEN 7.50 AND 9.50
  AND full_name LIKE '%a%'
ORDER BY cgpa DESC;

-- 4a. INNER JOIN: Display enrolled students and their course marks
SELECT s.student_id, s.full_name, c.course_code, c.course_name, e.marks
FROM Enrollment e
INNER JOIN Student s ON e.student_id = s.student_id
INNER JOIN Course c  ON e.course_id  = c.course_id
ORDER BY s.student_id, c.course_code;

-- 4b. LEFT JOIN: Display ALL students including those with zero enrollments (e.g. Arjun Reddy)
SELECT s.student_id, s.full_name, c.course_code, e.marks
FROM Student s
LEFT JOIN Enrollment e ON s.student_id = e.student_id
LEFT JOIN Course c     ON e.course_id  = c.course_id
ORDER BY s.student_id;

-- 5. GROUP BY, HAVING, COUNT, and AVG: Course-wise report (courses with >= 2 students)
SELECT c.course_code,
       c.course_name,
       COUNT(e.student_id)       AS enrolled_students,
       ROUND(AVG(e.marks), 2)    AS average_marks
FROM Course c
INNER JOIN Enrollment e ON c.course_id = e.course_id
GROUP BY c.course_id, c.course_code, c.course_name
HAVING COUNT(e.student_id) >= 2
ORDER BY average_marks DESC;

-- 6a. Transaction with COMMIT: Permanently enroll Student 111 into Course 206
BEGIN TRANSACTION;
INSERT INTO Enrollment (enrollment_id, student_id, course_id, marks, enrolled_date)
VALUES (19, 111, 206, 78.00, '2025-08-20');
COMMIT;

-- Verify COMMIT persisted enrollment_id 19
SELECT enrollment_id, student_id, course_id, marks FROM Enrollment WHERE enrollment_id = 19;

-- 6b. Transaction with ROLLBACK: Attempt invalid/unwanted update and roll back
BEGIN TRANSACTION;
UPDATE Student SET cgpa = 0.00 WHERE student_id = 101;
ROLLBACK;

-- Verify ROLLBACK preserved Aarav Sharma's original CGPA (8.85)
SELECT student_id, full_name, cgpa FROM Student WHERE student_id = 101;
