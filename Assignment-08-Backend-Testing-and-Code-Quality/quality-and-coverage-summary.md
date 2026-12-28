# Code Coverage & Quality Scan Summary — Assignment 8

## 1. JaCoCo Code Coverage Summary
Generated via `mvn test` (`jacoco-maven-plugin` `0.8.12`, raw data in [`evidence/jacoco-coverage.csv`](evidence/jacoco-coverage.csv)):

| Class | Instructions Missed | Instructions Covered | Instruction Coverage | Branches Covered |
|---|---|---|---|---|
| `GradeCalculator` | 0 | 36 | **100.0%** | 10 / 10 (100%) |
| `StudentService` | 0 | 74 | **100.0%** | 2 / 2 (100%) |
| `Student` | 0 | 18 | **100.0%** | — |
| `StudentRequest` | 0 | 12 | **100.0%** | — |
| `StudentNotFoundException` | 0 | 5 | **100.0%** | — |
| `DuplicateEmailException` | 0 | 5 | **100.0%** | — |
| `InMemoryStudentRepository` | 9 | 65 | 87.8% | 1 / 2 |
| `GlobalExceptionHandler` | 8 | 35 | 81.4% | — |
| `StudentController` | 6 | 19 | 76.0% | — |
| `BackendTestingApplication` | 5 | 3 | 37.5% | — |
| **Total** | **28** | **272** | **90.7%** | **12 / 13 (92.3%)** |

### What Code Coverage DOES Prove
- Identifies **dead or untested paths** (lines, instructions, and `if`/`else` branches that were never executed during tests).
- Confirms that core business logic (`GradeCalculator`, `StudentService`) had **100% instruction and branch execution**.

### What Code Coverage DOES NOT Prove
- **Assertion quality:** A test can execute 100% of lines without asserting the right outputs (weak or missing assertions).
- **Missing requirements / edge cases:** Coverage only measures code that was written, not missing validation rules or unhandled boundary scenarios.
- **Non-functional behavior:** It does not prove thread safety, latency, security, or production database behavior.

---

## 2. Static Code-Quality Scan (SpotBugs)
Executed `mvn spotbugs:check` (`spotbugs-maven-plugin` `4.8.6.6`, `<effort>Max</effort>`, `<threshold>Low</threshold>`):

- **Result:** `BugInstance size is 0` (`BUILD SUCCESS`) — zero defects detected across all compiled classes.

### Severity Classification Framework
| Severity | Meaning | Example | Action Required |
|---|---|---|---|
| **High / Critical** | Likely runtime crash, security vulnerability, or data corruption | Null dereference, SQL injection, resource leak | Fix immediately; block CI merge |
| **Medium** | Potential defect or maintainability risk under specific inputs | Unused return value, inefficient collection use | Fix in current sprint |
| **Low / Info** | Minor style or defensive-coding suggestion | Redundant null check, naming convention | Clean up opportunistically |
