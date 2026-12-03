# Day 02 — Assignment 2: Modern Java (8–21)

## 1. Assignment Title
**Assignment 2 — Modern Java (8–21): Streams, `Optional`, Text Blocks, and `switch` Expressions**

## 2. Objective
Build a modern Java 21 analytics service that computes student performance metrics using Stream pipelines, safely handles searches with `Optional`, maps marks to grades via `switch` expressions, and formats reports using Text Blocks.

## 3. Original Problem Statement
1. Build a Stream pipeline to calculate the number of passed students, highest mark, and average mark.
2. Use `Optional` to safely handle a student search that may return no result.
3. Create a text-block based report and use a `switch` expression to map marks to grades.

*Submission:* Submit source code, sample output, and a one-page explanation of the functional interfaces and stream operations used.

## 4. Concepts Covered
- **Java Stream API:** `filter`, `map`, `mapToDouble`, `count`, `max`, `average`, `findFirst`, `collect(Collectors.joining(...))`, `toList()`.
- **`Optional<T>` & `OptionalDouble`:** Safe null-free handling of absent search results and empty numeric aggregations (`orElse`, `ifPresentOrElse`).
- **Java `switch` Expressions:** Arrow-case syntax (`->`) with grouped labels (`case 10, 9 -> "A+"`) and `default`.
- **Java Text Blocks (`""" ... """`):** Clean multi-line string formatting with `.formatted(...)`.
- **Java `record`:** Immutable `Student` and `PerformanceSummary` data carriers.

## 5. Technologies Used
- **Language:** Java 21 LTS (`javac 21.0.6`, `java 21.0.6`)
- **Core APIs:** `java.util.stream.*`, `java.util.Optional`, `java.util.List`

## 6. Folder Structure
```text
Day-02-Modern-Java/
├── README.md
├── functional-and-streams-explanation.md
├── output.txt
├── src/
│   └── com/hcl/training/day02/
│       ├── Main.java
│       ├── PerformanceSummary.java
│       ├── Student.java
│       └── StudentAnalyticsService.java
└── test/
    └── com/hcl/training/day02/
        └── StudentAnalyticsServiceTest.java
```

## 7. Implementation Details
1. **[`Student.java`](src/com/hcl/training/day02/Student.java):** Immutable `record` validating `id > 0`, non-blank `name`, and `marks` in `[0.0, 100.0]`.
2. **[`PerformanceSummary.java`](src/com/hcl/training/day02/PerformanceSummary.java):** Immutable `record` holding `totalStudents`, `passedCount`, `highestMark`, and `averageMark`.
3. **[`StudentAnalyticsService.java`](src/com/hcl/training/day02/StudentAnalyticsService.java):**
   - `summarizePerformance(List<Student>)`: Stream pipelines for passed count, highest mark, and average mark.
   - `findById` / `findByName`: Returns `Optional<Student>` safely for present, missing, and invalid inputs.
   - `mapMarkToGrade(double)`: `switch` expression mapping 10-point buckets to `A+`, `A`, `B`, `C`, `D`, `F`.
   - `generateReport(List<Student>)`: Text-block report combining summary metrics and per-student grade rows.
4. **[`Main.java`](src/com/hcl/training/day02/Main.java):** Executes the report and demonstrates `Optional` search for present and missing students.

## 8. How to Execute the Project
From inside `Day-02-Modern-Java/`:

```powershell
# Compile source and test files
javac -d out src/com/hcl/training/day02/*.java test/com/hcl/training/day02/*.java

# Run the main application
java -cp out com.hcl.training.day02.Main

# Run the test suite
java -cp out com.hcl.training.day02.StudentAnalyticsServiceTest
```

## 9. Sample Input and Output
12 student records (IDs `101`–`112`) produce:
- **Total Students:** `12`
- **Passed (>=50):** `8` (`66.7%`)
- **Highest Mark:** `100.00`
- **Average Mark:** `61.00`

Full captured output is saved in [`output.txt`](output.txt), and the one-page explanation is in [`functional-and-streams-explanation.md`](functional-and-streams-explanation.md).

## 10. Testing Details
[`StudentAnalyticsServiceTest.java`](test/com/hcl/training/day02/StudentAnalyticsServiceTest.java) runs **33 assertions** covering:
- **Normal cases:** Stream summary metrics, `Optional` search hits, text-block report content.
- **Boundary cases:** Empty list, grade boundaries (`0.0`, `49.99`, `50.0`, `59.99`, `60.0`, `70.0`, `80.0`, `90.0`, `100.0`).
- **Invalid-input cases:** `null` lists, invalid/blank search keys, out-of-range/NaN marks.

**Result:** `33 passed, 0 failed`.

## 11. Learning Outcomes
- Stream pipelines separate filtering, mapping, and reduction cleanly without mutable loop state.
- `Optional` makes absence explicit in method signatures and eliminates accidental `NullPointerException`s.
- `switch` expressions and Text Blocks make Java 21 code significantly more concise and less error-prone.
