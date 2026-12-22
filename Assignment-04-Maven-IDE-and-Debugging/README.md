# Day 04 — Assignment 4: Maven, IDE, and Debugging

## 1. Assignment Title
**Assignment 4 — Maven, IDE, and Debugging**

## 2. Objective
Create a standard Maven Java 21 project with an external dependency (Google Gson) and JUnit 5 tests, execute Maven's `compile`, `test`, and `package` lifecycle phases, and practice systematic debugging using `jdb` breakpoints and stack-trace analysis.

## 3. Original Problem Statement
1. Create a Maven Java project using the standard directory structure.
2. Add one external dependency and explain why the project requires it.
3. Run Maven `compile`, `test`, and `package` phases.
4. Write a program with a logical defect, use breakpoints and variable inspection to identify it, and document the correction.
5. Inspect a supplied or self-created stack trace and identify the exception type, likely source, and next debugging step.

*Submission:* Submit `pom.xml`, source code, test output, and a short debugging report.

## 4. Concepts Covered
- **Maven Standard Directory Layout:** `src/main/java`, `src/test/java`, `pom.xml`, `target/`.
- **Maven Dependency Management:** External runtime dependency (`com.google.code.gson:gson:2.11.0`) and test-scoped dependency (`org.junit.jupiter:junit-jupiter:5.11.3`).
- **Maven Build Lifecycle:** `clean`, `compile`, `test` (Surefire), and `package` (`maven-jar-plugin` with `Main-Class`).
- **Debugger Inspection (`jdb`):** Setting line breakpoints (`stop at`), inspecting local variables (`locals`, `print`), and fixing off-by-one defects.
- **Stack Trace Triage:** Reading top-down JVM frames to identify exception type, exact failing line, and next debugging step.

## 5. Technologies Used
- **Build Tool:** Apache Maven 3.9.16
- **Language:** Java 21 LTS (`javac 21.0.6`, `jdb`)
- **Dependencies:** Google Gson `2.11.0`, JUnit 5 `5.11.3`

### Why Gson Is Required
Java's standard library does not include a built-in JSON serializer/deserializer. Adding `com.google.code.gson:gson:2.11.0` allows `GradeAnalyzer.toJson(List<Student>)` to convert Java `Student` records into pretty-printed JSON cleanly without manual string escaping.

## 6. Folder Structure
```text
Day-04-Maven-Debugging/
├── README.md
├── debugging-report.md
├── pom.xml
├── evidence/
│   ├── app-output.txt
│   ├── jdb-debug-session.txt
│   ├── maven-build-output.txt
│   └── stack-trace-output.txt
└── src/
    ├── main/java/com/hcl/training/day04/
    │   ├── App.java
    │   ├── BuggyGradeAnalyzer.java
    │   ├── GradeAnalyzer.java
    │   ├── StackTraceDemo.java
    │   └── Student.java
    └── test/java/com/hcl/training/day04/
        └── GradeAnalyzerTest.java
```

## 7. Implementation Details
- **[`pom.xml`](pom.xml):** Configures Java 21 compilation with debug symbols (`<debug>true</debug>`), Gson `2.11.0`, JUnit 5 `5.11.3`, Surefire, and executable JAR manifest.
- **[`GradeAnalyzer.java`](src/main/java/com/hcl/training/day04/GradeAnalyzer.java):** Computes validated averages and serializes `List<Student>` to JSON via Gson.
- **[`BuggyGradeAnalyzer.java`](src/main/java/com/hcl/training/day04/BuggyGradeAnalyzer.java):** Contains the intentional off-by-one defect (`i < marks.length - 1`) inspected with `jdb`.
- **[`StackTraceDemo.java`](src/main/java/com/hcl/training/day04/StackTraceDemo.java):** Generates a real `NumberFormatException` stack trace for analysis.
- **[`debugging-report.md`](debugging-report.md):** Documents both the `jdb` breakpoint inspection and stack-trace analysis.

## 8. How to Execute the Project
From inside `Day-04-Maven-Debugging/`:

```powershell
# Compile, run JUnit 5 tests, and package JAR
mvn clean compile test package
```

## 9. Sample Input and Output
- **Maven Build (`evidence/maven-build-output.txt`):** `Tests run: 5, Failures: 0, Errors: 0, Skipped: 0`, `BUILD SUCCESS`, packaged `target/day04-maven-debugging-1.0.0.jar`.
- **App Output (`evidence/app-output.txt`):** Prints `Average Marks: 85.67` and pretty-printed Gson JSON for 3 students.
- **Debugger Session (`evidence/jdb-debug-session.txt`):** Shows `sum = 170.0`, `marks.length = 3`, proving index `2` was skipped.
- **Stack Trace (`evidence/stack-trace-output.txt`):** Captures `NumberFormatException` at `StackTraceDemo.java:13`.

## 10. Testing Details
[`GradeAnalyzerTest.java`](src/test/java/com/hcl/training/day04/GradeAnalyzerTest.java) runs **5 JUnit 5 tests** covering:
- **Normal:** Average of `{80.0, 90.0, 100.0}` equals `90.0`, and Gson JSON serialization contains expected fields.
- **Boundary:** `{0.0}`, `{100.0}`, `{0.0, 100.0}`.
- **Invalid inputs:** `null` array, empty array, negative mark, mark `> 100`, `NaN`, and `null` student list.

**Result:** `Tests run: 5, Failures: 0, Errors: 0, Skipped: 0`.

## 11. Learning Outcomes
- **Maven Lifecycle:** `compile` compiles main sources, `test` runs Surefire tests, and `package` builds the distributable JAR in `target/` (excluded from Git via `.gitignore`).
- **Debugging:** Breakpoints and variable inspection (`locals`, `print`) expose off-by-one and state bugs immediately without guesswork.
