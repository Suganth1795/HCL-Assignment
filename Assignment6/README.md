# Assignment 6 – Spring Core, Spring Boot, and REST

Spring Boot REST service for managing student records with layered architecture, Bean Validation, centralized `@ControllerAdvice` exception handling, and OpenAPI documentation.

## Architecture Overview

The project follows a standard layered architecture where each layer has a clear responsibility:

1. **Controller (`StudentController`)** – Exposes `/api/students` REST endpoints (`GET`, `POST`, `PUT`, `PATCH`, `DELETE`), triggers `@Valid` request validation, and returns HTTP status codes.
2. **DTO (`StudentRequest`, `StudentPatchRequest`, `StudentResponse`)** – Decouples API contracts from the database entity and carries Bean Validation rules (`@NotBlank`, `@Email`, `@Min`, `@Max`, `@DecimalMin`, `@DecimalMax`).
3. **Service (`StudentService`)** – Contains business logic, duplicate-email checks, partial update handling (`PATCH`), and entity-to-DTO mapping inside `@Transactional` boundaries.
4. **Repository (`StudentRepository`)** – Extends `JpaRepository<Student, Long>` for persistence on an in-memory H2 database.
5. **Entity (`Student`)** – JPA entity mapped to the `students` table.
6. **Exception Handling (`GlobalExceptionHandler`)** – Uses `@ControllerAdvice` to convert `StudentNotFoundException` (`404`), `DuplicateEmailException` (`409`), `MethodArgumentNotValidException` (`400`), and unexpected errors (`500`) into a consistent `ApiError` JSON response.

## API Endpoints

| Method | Endpoint | Description | Success Status |
|---|---|---|---|
| `GET` | `/api/students` | List all students (optional `?department=`) | `200 OK` |
| `GET` | `/api/students/{id}` | Get student by ID | `200 OK` |
| `POST` | `/api/students` | Create a new student | `201 Created` |
| `PUT` | `/api/students/{id}` | Replace an existing student | `200 OK` |
| `PATCH` | `/api/students/{id}` | Partially update a student | `200 OK` |
| `DELETE` | `/api/students/{id}` | Delete a student | `204 No Content` |

## Sample Request & Response

**POST `/api/students`**
```json
{
  "name": "Arjun Kumar",
  "email": "arjun.kumar@college.edu",
  "department": "CSE",
  "semester": 6,
  "gpa": 8.75
}
```

**Response (`201 Created`)**
```json
{
  "id": 1,
  "name": "Arjun Kumar",
  "email": "arjun.kumar@college.edu",
  "department": "CSE",
  "semester": 6,
  "gpa": 8.75
}
```

## OpenAPI Documentation

When the application is running:
- **Swagger UI:** `http://localhost:8080/swagger-ui.html`
- **OpenAPI JSON:** `http://localhost:8080/v3/api-docs`

## How to Build, Test, and Run

```powershell
cd Assignments/Assignment6
mvn test
mvn spring-boot:run
```
