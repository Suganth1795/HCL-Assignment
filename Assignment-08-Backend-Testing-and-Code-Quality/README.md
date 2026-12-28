# Assignment 08 — Backend Testing and Code Quality

## 1. Assignment Title
**Assignment 8 — Backend Testing and Code Quality (JUnit 5, Mockito, MockMvc, JaCoCo, SpotBugs)**

## 2. Objective
Implement a Spring Boot student grading service and REST API backed by comprehensive JUnit 5 parameterized unit tests, Mockito repository-mocking tests, `MockMvc` integration tests, JaCoCo code coverage reporting, and SpotBugs static code-quality analysis.

## 3. Original Problem Statement
1. Write JUnit 5 unit tests for a grade calculator or student service.
2. Use parameterized tests for boundary marks such as `0`, `49`, `50`, `74`, `75`, and `100`.
3. Use Mockito to mock a repository dependency and verify service behavior.
4. Write at least one integration or `MockMvc` test for a REST endpoint.
5. Generate a code coverage report and explain what it does and does not prove.
6. Run a code-quality scan if available and classify findings by severity.

*Submission:* Submit test source files, test reports, coverage report, and a brief defect/quality summary.

## 4. Concepts Covered
- **JUnit 5 Parameterized Testing:** `@ParameterizedTest`, `@CsvSource`, `@ValueSource`.
- **Mockito Unit Testing:** `@ExtendWith(MockitoExtension.class)`, `@Mock`, `when(...)`, `verify(...)`, `never()`.
- **Spring Boot `MockMvc` Integration Testing:** `@SpringBootTest`, `@AutoConfigureMockMvc`, HTTP status and JSONPath assertions.
- **Code Coverage (JaCoCo):** Instruction and branch coverage metrics and their limitations.
- **Static Analysis (SpotBugs):** Bytecode defect scanning and severity classification.

## 5. Technologies Used
- **Framework:** Spring Boot `3.4.0` (Web, Validation, Test)
- **Language:** Java 21 LTS
- **Testing & Quality:** JUnit 5, Mockito, Spring MockMvc, JaCoCo `0.8.12`, SpotBugs `4.8.6.6`

## 6. Folder Structure
```text
Assignment-08-Backend-Testing-and-Code-Quality/
├── README.md
├── pom.xml
├── quality-and-coverage-summary.md
├── evidence/
│   ├── jacoco-coverage.csv
│   └── maven-test-and-scan.txt
└── src/
    ├── main/java/com/hcl/training/day08/
    │   ├── BackendTestingApplication.java
    │   ├── controller/StudentController.java
    │   ├── dto/StudentRequest.java
    │   ├── exception/{DuplicateEmailException,GlobalExceptionHandler,StudentNotFoundException}.java
    │   ├── model/Student.java
    │   ├── repository/{InMemoryStudentRepository,StudentRepository}.java
    │   └── service/{GradeCalculator,StudentService}.java
    └── test/java/com/hcl/training/day08/
        ├── controller/StudentControllerIntegrationTest.java
        └── service/{GradeCalculatorTest,StudentServiceTest}.java
```

## 7. Implementation Details
- **[`GradeCalculator.java`](src/main/java/com/hcl/training/day08/service/GradeCalculator.java):** Maps marks `0–49` -> `F`, `50–74` -> `B`, `75–100` -> `A`, rejecting out-of-range marks.
- **[`StudentService.java`](src/main/java/com/hcl/training/day08/service/StudentService.java):** Coordinates duplicate-email checks, grade computation, and repository persistence.
- **[`StudentController.java`](src/main/java/com/hcl/training/day08/controller/StudentController.java):** Exposes `POST /api/students`, `GET /api/students/{id}`, and `GET /api/students` with `@Valid` and `@RestControllerAdvice` error handling.

## 8. How to Execute the Project
From inside `Assignment-08-Backend-Testing-and-Code-Quality/`:

```powershell
mvn clean test spotbugs:check
```

## 9. Sample Input and Output
- **Surefire Test Run:** `Tests run: 17, Failures: 0, Errors: 0, Skipped: 0`.
- **JaCoCo Coverage:** **90.7%** instruction coverage (`GradeCalculator` and `StudentService` at **100%**).
- **SpotBugs:** `BugInstance size is 0` (`BUILD SUCCESS`).

See [`evidence/maven-test-and-scan.txt`](evidence/maven-test-and-scan.txt) and [`quality-and-coverage-summary.md`](quality-and-coverage-summary.md).

## 10. Testing Details
- [`GradeCalculatorTest.java`](src/test/java/com/hcl/training/day08/service/GradeCalculatorTest.java): 10 parameterized tests (`0`, `49`, `50`, `74`, `75`, `100`, plus `-1`, `-50`, `101`, `150`).
- [`StudentServiceTest.java`](src/test/java/com/hcl/training/day08/service/StudentServiceTest.java): 4 Mockito tests verifying `save`, `findById`, `DuplicateEmailException`, and `StudentNotFoundException`.
- [`StudentControllerIntegrationTest.java`](src/test/java/com/hcl/training/day08/controller/StudentControllerIntegrationTest.java): 3 `MockMvc` tests (`201 Created`, `200 OK`, `404 Not Found`, `400 Bad Request`).

## 11. Learning Outcomes
- Parameterized tests eliminate copy-pasted test methods for boundary values.
- Mockito isolates service logic from database state and verifies exact repository interactions.
- High coverage is a useful signal for untested paths, not a substitute for meaningful assertions.
