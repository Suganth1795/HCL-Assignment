# Assignment 09 — Logging and Monitoring

## 1. Assignment Title
**Assignment 9 — Logging and Monitoring (SLF4J, Logback MDC, Log Sanitization, Spring Boot Actuator)**

## 2. Objective
Configure structured SLF4J/Logback logging in a Spring Boot 3.4 application with appropriate log levels (`INFO`, `WARN`, `ERROR`), request correlation IDs via MDC, strict PII/secret redaction, and a production monitoring checklist.

## 3. Original Problem Statement
1. Add SLF4J logging to a Spring Boot application.
2. Choose appropriate log levels for application startup, validation failure, and service failure.
3. Include a request or correlation identifier in diagnostic logs.
4. Review the logs and remove passwords, tokens, and unnecessary personal information.
5. Prepare a basic production monitoring checklist covering availability, latency, errors, and resource use.

*Submission:* Submit a sample sanitized log extract and monitoring checklist.

## 4. Concepts Covered
- **SLF4J & Logback:** Standardized logging facade (`LoggerFactory.getLogger`) with custom `logback-spring.xml` pattern.
- **MDC (Mapped Diagnostic Context):** Attaching `corrId` per HTTP request via `OncePerRequestFilter` and clearing it in `finally`.
- **Log Level Strategy:** `INFO` (startup & business events), `WARN` (validation errors), `ERROR` (service failures).
- **Log Sanitization:** Masking emails (`a***@hcl.edu`), redacting passwords/tokens (`[REDACTED]`), and stripping CR/LF from headers.
- **Observability:** Spring Boot Actuator `/actuator/health`, `/actuator/info`, `/actuator/metrics`.

## 5. Technologies Used
- **Framework:** Spring Boot `3.4.0` (Web, Validation, Actuator, Test)
- **Logging:** SLF4J + Logback
- **Language:** Java 21 LTS

## 6. Folder Structure
```text
Assignment-09-Logging-and-Monitoring/
├── README.md
├── monitoring-checklist.md
├── pom.xml
├── evidence/
│   ├── maven-test-output.txt
│   └── sanitized-log-extract.txt
└── src/
    ├── main/
    │   ├── java/com/hcl/training/day09/
    │   │   ├── LoggingMonitoringApplication.java
    │   │   ├── controller/StudentController.java
    │   │   ├── dto/StudentRegistrationRequest.java
    │   │   ├── exception/GlobalExceptionHandler.java
    │   │   └── logging/{CorrelationIdFilter,LogSanitizer}.java
    │   └── resources/
    │       ├── application.properties
    │       └── logback-spring.xml
    └── test/java/com/hcl/training/day09/
        └── LoggingAndCorrelationTest.java
```

## 7. Implementation Details
- **[`CorrelationIdFilter.java`](src/main/java/com/hcl/training/day09/logging/CorrelationIdFilter.java):** Reads/sanitizes `X-Correlation-ID` (or generates UUID), puts it in `MDC`, sets the response header, and removes it in `finally`.
- **[`LogSanitizer.java`](src/main/java/com/hcl/training/day09/logging/LogSanitizer.java):** Masks email PII and redacts secrets.
- **[`GlobalExceptionHandler.java`](src/main/java/com/hcl/training/day09/exception/GlobalExceptionHandler.java):** Logs validation failures at `WARN` and unhandled service failures at `ERROR`.

## 8. How to Execute the Project
From inside `Assignment-09-Logging-and-Monitoring/`:

```powershell
mvn clean test
```

## 9. Sample Input and Output
See the sanitized log extract in [`evidence/sanitized-log-extract.txt`](evidence/sanitized-log-extract.txt) and full test run in [`evidence/maven-test-output.txt`](evidence/maven-test-output.txt).

## 10. Testing Details
[`LoggingAndCorrelationTest.java`](src/test/java/com/hcl/training/day09/LoggingAndCorrelationTest.java) uses Spring Boot's `OutputCaptureExtension` (`CapturedOutput`) to verify **4 tests**:
- `INFO` log with `corrId=corr-day09-101`, masked email `a***@hcl.edu`, `[REDACTED]` secrets, and zero raw password/token/email leaks.
- `WARN` log with `corrId=corr-day09-warn` on validation failure.
- `ERROR` log with `corrId=corr-day09-err` on service failure.
- `/actuator/health` returning `200 OK` (`UP`).

**Result:** `Tests run: 4, Failures: 0, Errors: 0, Skipped: 0`.

## 11. Learning Outcomes
- Always clear `MDC` in a `finally` block because servlet container threads are pooled and reused across requests.
- Never log raw credentials, authorization headers, or unmasked PII—even inside validation error messages.
