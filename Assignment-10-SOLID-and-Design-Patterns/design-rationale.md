# Design Rationale & Class Diagram — Assignment 10

## 1. SRP Violation & Refactoring

### Before: `LegacyStudentManager`
[`LegacyStudentManager`](src/main/java/com/hcl/training/day10/legacy/LegacyStudentManager.java) had **three distinct reasons to change** (violating the Single Responsibility Principle):
1. Input validation rules (name, email, marks).
2. Database persistence (`HashMap` storage).
3. Email notification formatting and delivery.

It also violated the **Dependency Inversion Principle (DIP)** by hardcoding both storage and `System.out` SMTP logic, making it impossible to unit test without side effects.

### After: Refactored Class Diagram

```mermaid
classDiagram
    class StudentRegistrationService {
        -StudentValidator validator
        -StudentRepository repository
        -NotificationSender notificationSender
        -GradingStrategy gradingStrategy
        +register(name, email, marks) Student
    }

    class StudentValidator {
        +validate(name, email, marks) void
    }

    class StudentRepository {
        <<interface>>
        +save(Student) Student
        +findByEmail(String) Optional~Student~
        +findAll() List~Student~
    }

    class NotificationSender {
        <<interface>>
        +sendWelcome(Student) void
    }

    class GradingStrategy {
        <<interface>>
        +calculateGrade(double) String
    }

    StudentRegistrationService --> StudentValidator
    StudentRegistrationService --> StudentRepository
    StudentRegistrationService --> NotificationSender
    StudentRegistrationService --> GradingStrategy
    StudentRepository <|.. InMemoryStudentRepository
    NotificationSender <|.. EmailNotificationSender
    GradingStrategy <|.. StandardGradingStrategy
    GradingStrategy <|.. StrictHonorsGradingStrategy
```

## 2. Appropriate Use Cases for Core Design Patterns

| Pattern | Appropriate Use Case |
|---|---|
| **Factory** | Creating different `NotificationSender` instances (`Email`, `SMS`, `Push`) based on a configuration string without exposing `new` logic to callers. |
| **Adapter** | Wrapping a legacy third-party SMS gateway SDK (with an incompatible method signature like `dispatchText(phone, body)`) behind our `NotificationSender` interface. |
| **Repository** | Abstracting persistence (`StudentRepository`) so business services work identically against `InMemoryStudentRepository` in tests and a JPA/SQL database in production. |
| **Builder** | Constructing complex immutable objects with many optional fields (e.g., a `CourseEnrollmentReport` with optional filters, pagination, and export flags) without telescoping constructors. |

## 3. Why Unnecessary Patterns Hurt Maintainability
Introducing a design pattern without a real design need (speculative generality / over-engineering):
- **Increases indirection:** Simple 10-line logic gets split across interfaces, factories, and wrappers, forcing developers to jump through 5 files to trace one call.
- **Raises cognitive load:** New team members must understand abstract pattern plumbing even when only one concrete implementation will ever exist.
- **Slows refactoring:** Premature abstractions lock in the wrong boundaries before requirements stabilize. Follow **YAGNI** ("You Aren't Gonna Need It") and introduce patterns when real variation or coupling pain appears.
