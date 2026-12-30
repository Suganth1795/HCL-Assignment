# Assignment 10 — SOLID and Design Patterns

## 1. Assignment Title
**Assignment 10 — SOLID Principles, Constructor Injection, and Design Patterns**

## 2. Objective
Identify and refactor a Single Responsibility Principle (SRP) violation, implement interchangeable algorithms using the `Strategy` pattern, wire dependencies via constructor injection against abstractions (DIP), and document real-world pattern trade-offs.

## 3. Original Problem Statement
1. Inspect a class that performs validation, database access, and email sending. Identify its Single Responsibility violation and refactor it.
2. Implement a `Strategy` interface with at least two interchangeable algorithms.
3. Use constructor injection so a service depends on an abstraction rather than a concrete implementation.
4. Identify one appropriate use case each for `Factory`, `Adapter`, `Repository`, and `Builder` patterns.
5. Explain why introducing a pattern without a real design need can make code harder to maintain.

*Submission:* Submit class diagrams or simple sketches, source code, and a short design rationale.

## 4. Concepts Covered
- **SRP (Single Responsibility Principle):** Separating validation (`StudentValidator`), persistence (`StudentRepository`), notification (`NotificationSender`), and grading (`GradingStrategy`).
- **OCP & Strategy Pattern:** Swapping `StandardGradingStrategy` and `StrictHonorsGradingStrategy` without modifying `StudentRegistrationService`.
- **DIP & Constructor Injection:** `StudentRegistrationService` receives interfaces via its constructor.
- **Pattern Literacy:** Factory, Adapter, Repository, Builder, and avoiding over-engineering.

## 5. Technologies Used
- **Language:** Java 21 LTS
- **Build & Test:** Apache Maven, JUnit 5 (`5.11.3`)

## 6. Folder Structure
```text
Assignment-10-SOLID-and-Design-Patterns/
├── README.md
├── design-rationale.md
├── pom.xml
├── evidence/
│   ├── demo-output.txt
│   └── test-output.txt
└── src/
    ├── main/java/com/hcl/training/day10/
    │   ├── Main.java
    │   ├── legacy/LegacyStudentManager.java
    │   ├── model/Student.java
    │   ├── notification/{EmailNotificationSender,NotificationSender}.java
    │   ├── repository/{InMemoryStudentRepository,StudentRepository}.java
    │   ├── service/StudentRegistrationService.java
    │   ├── strategy/{GradingStrategy,StandardGradingStrategy,StrictHonorsGradingStrategy}.java
    │   └── validation/StudentValidator.java
    └── test/java/com/hcl/training/day10/service/
        └── StudentRegistrationServiceTest.java
```

## 7. Implementation Details
- **Before:** [`LegacyStudentManager.java`](src/main/java/com/hcl/training/day10/legacy/LegacyStudentManager.java) bundles validation, DB, and email in one class.
- **After:** [`StudentRegistrationService.java`](src/main/java/com/hcl/training/day10/service/StudentRegistrationService.java) delegates to `StudentValidator`, `StudentRepository`, `NotificationSender`, and `GradingStrategy` injected via constructor.
- **Design Rationale & Diagram:** [`design-rationale.md`](design-rationale.md).

## 8. How to Execute the Project
From inside `Assignment-10-SOLID-and-Design-Patterns/`:

```powershell
mvn clean test
java -cp target\classes com.hcl.training.day10.Main
```

## 9. Sample Input and Output
For marks `55.0`, `StandardGradingStrategy` assigns grade `B`, whereas `StrictHonorsGradingStrategy` assigns `F` (and `88.0` receives `A+`). See [`evidence/demo-output.txt`](evidence/demo-output.txt).

## 10. Testing Details
[`StudentRegistrationServiceTest.java`](src/test/java/com/hcl/training/day10/service/StudentRegistrationServiceTest.java) runs **4 JUnit 5 tests** covering both grading strategies, constructor-injected test stubs, invalid input rejection without side effects, and null-dependency guards.

**Result:** `Tests run: 4, Failures: 0, Errors: 0, Skipped: 0` (`BUILD SUCCESS`).

## 11. Learning Outcomes
- Constructor injection makes dependencies explicit and enables fast unit testing with simple in-memory fakes/lambdas.
- Design patterns solve specific coupling or extensibility problems—never add them just for the sake of using a pattern.
