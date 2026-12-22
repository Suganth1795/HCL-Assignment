# Schema Diagram, Normalization & Transaction Behavior (Assignment 5)

## 1. Entity-Relationship (ER) Schema Diagram

```mermaid
erDiagram
    STUDENT ||--o{ ENROLLMENT : "enrolls in"
    COURSE  ||--o{ ENROLLMENT : "has"

    STUDENT {
        int student_id PK
        varchar full_name
        varchar email UK
        varchar department
        decimal cgpa
        date enrolled_on
    }

    COURSE {
        int course_id PK
        varchar course_code UK
        varchar course_name
        int credits
        varchar instructor
    }

    ENROLLMENT {
        int enrollment_id PK
        int student_id FK
        int course_id FK
        decimal marks
        date enrolled_date
    }
```

## 2. Normalization Explanation (1NF -> 2NF -> 3NF)
- **1NF (First Normal Form):** Every column holds atomic values (no comma-separated course lists inside `Student`), and each table has a Primary Key (`student_id`, `course_id`, `enrollment_id`).
- **2NF (Second Normal Form):** Because `Student` and `Course` are separated from the many-to-many junction table `Enrollment`, non-key attributes like `course_name` and `instructor` depend on the whole `course_id` key rather than a partial composite key `(student_id, course_id)`.
- **3NF (Third Normal Form):** No transitive dependencies exist inside `Enrollment` (student details live only in `Student`, course details live only in `Course`, and `Enrollment` stores only the relationship attributes `marks` and `enrolled_date` plus foreign keys). A `UNIQUE (student_id, course_id)` constraint prevents duplicate enrollments.

## 3. Transaction Behavior (`COMMIT` and `ROLLBACK`)
A database transaction groups SQL operations into an atomic unit of work (**ACID**):
- **Atomicity:** Either all changes in the transaction succeed together (`COMMIT`) or none take effect (`ROLLBACK`).
- **`COMMIT` Demo:** `BEGIN TRANSACTION;` inserts `enrollment_id = 19` for student `111` into course `206` and runs `COMMIT;`, making the row permanently visible.
- **`ROLLBACK` Demo:** `BEGIN TRANSACTION;` updates `Student 101`'s `cgpa` to `0.00`, then executes `ROLLBACK;`, undoing the change and leaving `cgpa = 8.85` intact.
