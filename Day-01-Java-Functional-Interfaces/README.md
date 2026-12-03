# Day 01 — Assignment 1: Student Collection & Functional Interfaces

## 1. Assignment Title
**Assignment 1 — Java Collections and Functional Interfaces (`Predicate`, `Function`, `Consumer`)**

## 2. Objective
Create an immutable `Student` model, store at least ten student records in a collection, and process them using Java's built-in functional interfaces (`Predicate<T>`, `Function<T, R>`, and `Consumer<T>`) with proper input validation and automated tests.

## 3. Original Problem Statement
1. Create a `Student` class or record with student ID, name, and marks. Store at least ten students in a collection.
2. Use `Predicate` to filter students who scored 50 or above. Use `Function` to convert each student into a display string and `Consumer` to print the result.

## 4. Concepts Covered
- **Java `record`:** Concise, immutable data carrier (`record Student(int id, String name, double marks)`) with a compact constructor for validation.
- **`Predicate<T>` (`java.util.function.Predicate`):** Represents a boolean-valued function (`boolean test(T t)`) used for filtering conditions.
- **`Function<T, R>` (`java.util.function.Function`):** Represents a transformation (`R apply(T t)`) that converts a `Student` into a formatted `String`.
- **`Consumer<T>` (`java.util.function.Consumer`):** Represents an operation (`void accept(T t)`) that consumes a value without returning anything (e.g., printing to `System.out`).
- **Defensive Validation:** Rejecting invalid IDs (`<= 0`), blank/null names, out-of-range marks (`< 0` or `> 100` or `NaN`), and `null` functional arguments.

## 5. Technologies Used
- **Language:** Java 21 LTS (`javac 21.0.6`, `java 21.0.6`)
- **Core APIs:** `java.util.List`, `java.util.ArrayList`, `java.util.Objects`, `java.util.function.{Predicate, Function, Consumer}`

## 6. Folder Structure
```text
Day-01-Java-Functional-Interfaces/
├── README.md
├── evidence/
│   └── execution-output.txt
├── src/
│   └── com/hcl/training/day01/
│       ├── Main.java
│       ├── Student.java
│       └── StudentProcessor.java
└── test/
    └── com/hcl/training/day01/
        └── StudentProcessorTest.java
```

## 7. Implementation Details
1. **[`Student.java`](src/com/hcl/training/day01/Student.java):**
   - Implemented as a Java `record` with `id`, `name`, and `marks`.
   - Compact constructor validates `id > 0`, `name` is non-null and non-blank (and trims whitespace), and `marks` is within `[0.0, 100.0]` and not `NaN`.
2. **[`StudentProcessor.java`](src/com/hcl/training/day01/StudentProcessor.java):**
   - `filterStudents(List<Student>, Predicate<Student>)`: Filters students matching the predicate.
   - `formatStudents(List<Student>, Function<Student, String>)`: Converts each student to a display string.
   - `processAndPrint(List<Student>, Predicate<Student>, Function<Student, String>, Consumer<String>)`: Chains filtering, formatting, and consuming, returning the count of processed students.
3. **[`Main.java`](src/com/hcl/training/day01/Main.java):**
   - Populates an immutable `List<Student>` with **12 students** (including boundary marks `0.0`, `49.0`, `50.0`, and `100.0`).
   - Defines `scoredFiftyOrAbove` (`Predicate<Student>`), `toDisplayString` (`Function<Student, String>`), and `printLine` (`Consumer<String>`), then prints all students followed by only passing students.

## 8. How to Execute the Project
From inside `Day-01-Java-Functional-Interfaces/`:

```powershell
# Compile source and test files
javac -d out src/com/hcl/training/day01/*.java test/com/hcl/training/day01/*.java

# Run the main application
java -cp out com.hcl.training.day01.Main

# Run the test suite
java -cp out com.hcl.training.day01.StudentProcessorTest
```

## 9. Sample Input and Output
The program initializes 12 student records (IDs `101`–`112`) with marks ranging from `0.00` to `100.00`.
When filtered with `marks >= 50.0`, **8 of 12** students pass (IDs `101, 102, 104, 106, 107, 108, 110, 112`).

See full captured output in [`evidence/execution-output.txt`](evidence/execution-output.txt).

## 10. Testing Details
[`StudentProcessorTest.java`](test/com/hcl/training/day01/StudentProcessorTest.java) runs **18 automated assertions** covering:
- **Normal cases:** Filtering and formatting a mixed list of passing/failing students.
- **Boundary cases:** Marks `0.0`, `49.99`, `50.0` (inclusive pass threshold), `100.0`, and an empty list.
- **Invalid-input cases:** `id <= 0`, `null`/blank `name`, marks `< 0` / `> 100` / `NaN`, and `null` arguments to `StudentProcessor`.

**Result:** `18 passed, 0 failed`.

## 11. Learning Outcomes
- **Why Functional Interfaces?** They allow behavior (a filter rule, a formatting rule, an output action) to be passed as parameters, decoupling business logic from specific implementations.
- **Real-world usage:** Spring Data / Java Streams (`filter` takes `Predicate`, `map` takes `Function`, `forEach` takes `Consumer`), validation pipelines, and event handlers.
- **Common mistakes:**
  - Mutating external state inside a `Predicate` or `Function` (side effects make code hard to debug).
  - Forgetting boundary checks (`>= 50` vs `> 50`).
  - Not validating `null` inputs before calling `.test()`, `.apply()`, or `.accept()`.
