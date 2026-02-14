# Academic Enrollment System

**Enrolli** — A RESTful API for managing university course registration: students, professors, courses, course offerings (course + professor + term), and enrollments.

---

## Table of Contents

- [Features](#features)
- [Tech Stack](#tech-stack)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
- [Running Tests](#running-tests)
- [API Documentation (Swagger)](#api-documentation-swagger)
- [Database](#database)
- [Domain Model](#domain-model)
- [API Reference](#api-reference)
- [Sample Request / Response](#sample-request--response)
- [Project Structure](#project-structure) (includes Postman collection)
- [Error Handling](#error-handling)
- [Design Patterns](#design-patterns)
- [Future Improvements](#future-improvements)

---

## Features

- **Students** — Create and list students (unique student number).
- **Professors** — Create and list professors (unique professor code).
- **Courses** — Create and list courses (unique course code, title, credits).
- **Course offerings** — Define an offering: a course taught by a professor in a given term (with capacity and status).
- **Enrollments** — Enroll a student in a course offering; list a student’s enrollments for a term.
- **Validation** — Request validation with clear error messages.
- **OpenAPI** — Interactive API docs via Swagger UI.
- **Tests** — Unit tests (services) and integration tests (controllers).

---

## Tech Stack

| Layer        | Technology                |
|-------------|---------------------------|
| Framework   | Spring Boot 4             |
| Language    | Java 21                   |
| Persistence | Spring Data JPA           |
| Database    | H2 (in-memory)            |
| API Docs    | SpringDoc OpenAPI 3 (Swagger) |
| Validation  | Jakarta Validation        |
| Build       | Maven 3.9+                |
| Utilities   | Lombok                    |

---

## Prerequisites

- **Java 21**
- **Maven 3.9+**

Check Java:

```bash
java -version
```

---

## Getting Started

**1. Clone the repository**

```bash
git clone https://github.com/MiladTehrany/academic-enrollment-system.git
cd academic-enrollment-system
```

**2. Run the application**

**Linux / macOS:**

```bash
./mvnw spring-boot:run
```

**Windows:**

```bash
mvnw.cmd spring-boot:run
```

**3. Access**

- Application: [http://localhost:8080](http://localhost:8080)
- Swagger UI: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)
- H2 Console: [http://localhost:8080/h2-console](http://localhost:8080/h2-console) (if enabled in `application.yaml`)

---

## Running Tests

**Linux / macOS:**

```bash
./mvnw test
```

**Windows:**

```bash
mvnw.cmd test
```

Included tests:

- **Unit tests** — Service layer (e.g. `StudentServiceImplTest`, `EnrollmentServiceImplTest`).
- **Integration tests** — Controller layer with MockMvc (e.g. `StudentControllerIT`, `EnrollmentControllerIT`).
- **Error scenarios** — Validation, not-found, and conflict cases.

---

## API Documentation (Swagger)

When the app is running, open:

- **Swagger UI:** [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

All endpoints are documented with request/response schemas and error responses (`application/problem+json`).

---

## Database

- **H2** in-memory database; schema is created from JPA entities.
- Optional: enable H2 Console in `src/main/resources/application.yaml` for debugging:

```yaml
spring:
  h2:
    console:
      enabled: true
```

---

## Domain Model

- **Student** — `fullName`, `studentNumber` (unique).
- **Professor** — `fullName`, `professorCode` (unique).
- **Course** — `title`, `courseCode` (unique), `credits`.
- **CourseOffering** — A **course** taught by a **professor** in a **term**; has `capacity` and `status` (e.g. OPEN, CLOSED). Unique on (course, professor, term).
- **Enrollment** — A **student** enrolled in a **course offering**; has `enrollmentStatus` (ENROLLED, DROPPED). Unique on (student, offering).

All entities extend **BaseEntity** (`id`, `version`, `createdAt`, `updatedAt`).

**Relationships (conceptual):**

```
Student 1──* Enrollment *──1 CourseOffering
CourseOffering *──1 Course
CourseOffering *──1 Professor
```

---

## API Reference

Base path: `/api`.

| Method | Path | Description |
|--------|------|-------------|
| **Students** | | |
| `POST` | `/api/students` | Create student |
| `GET` | `/api/students` | List all students |
| `GET` | `/api/students/{id}` | Get student by id |
| **Professors** | | |
| `POST` | `/api/professors` | Create professor |
| `GET` | `/api/professors` | List all professors |
| `GET` | `/api/professors/{id}` | Get professor by id |
| **Courses** | | |
| `POST` | `/api/courses` | Create course |
| `GET` | `/api/courses` | List all courses |
| `GET` | `/api/courses/{id}` | Get course by id |
| **Course offerings** | | |
| `POST` | `/api/offering` | Create course offering |
| `GET` | `/api/offering?term={term}` | List offerings by term |
| `GET` | `/api/offering/{id}` | Get offering by id |
| **Enrollments** | | |
| `POST` | `/api/enrollments` | Enroll student in offering |
| `GET` | `/api/enrollments?studentId={id}&term={term}` | List student enrollments for term |

---

## Sample Request / Response

**Create student**

```http
POST /api/students
Content-Type: application/json

{
  "fullName": "Javad Azimi",
  "studentNumber": "401234567"
}
```

**Response (201 Created)**

```json
{
  "id": 1,
  "fullName": "Javad Azimi",
  "studentNumber": "401234567"
}
```

**Enroll student**

```http
POST /api/enrollments
Content-Type: application/json

{
  "studentId": 1,
  "courseOfferingId": 1
}
```

**Validation error (400)** — `application/problem+json`:

```json
{
  "type": "https://errors.enrolli.ir/validation",
  "title": "Validation Failed",
  "status": 400,
  "detail": "Request validation failed.",
  "errors": {
    "fullName": "must not be blank",
    "studentNumber": "must not be blank"
  },
  "timestamp": "2026-02-14T12:00:00Z",
  "path": "/api/students"
}
```

---

## Project Structure

```
postman/
└── Academic Enrollment System.postman_collection.json   # Postman collection for API testing

src/main/java/ir/enrolli/
├── EnrolliApplication.java
├── config/
│   └── OpenApiConfig.java          # OpenAPI / Swagger info
├── controller/                     # REST controllers
│   ├── StudentController.java
│   ├── ProfessorController.java
│   ├── CourseController.java
│   ├── CourseOfferingController.java
│   └── EnrollmentController.java
├── exception/
│   ├── GlobalExceptionHandler.java # ProblemDetail for all errors
│   ├── ResourceNotFoundException.java
│   └── ConflictException.java
├── model/
│   ├── dto/                        # Request/response DTOs
│   ├── entity/                     # JPA entities
│   └── enumeration/                # EnrollmentStatus, OfferingStatus
├── repository/                     # Spring Data JPA repositories
└── service/
    ├── impl/                       # Service implementations
    └── *.java                      # Service interfaces

src/test/java/ir/enrolli/
├── *ControllerIT.java              # Controller integration tests
├── *ServiceImplTest.java           # Service unit tests
└── EnrolliApplicationTests.java
```

**Postman collection** — Import `postman/Academic Enrollment System.postman_collection.json` into [Postman](https://www.postman.com/) to run all API requests. The collection uses variables (e.g. `studentId`, `courseId`, `offeringId`) that are set from responses so you can run requests in sequence. Ensure the app is running at `http://localhost:8080` before sending requests.

---

## Error Handling

Errors are returned as **RFC 7807 Problem Details** (`application/problem+json`):

| HTTP | Title / Use case |
|------|-------------------|
| `400` | Validation failed (e.g. invalid body or query params) |
| `404` | Resource not found (e.g. student or offering id) |
| `409` | Conflict (e.g. duplicate enrollment, capacity exceeded, duplicate offering) |
| `500` | Unhandled exception |

Each response includes `type`, `title`, `status`, `detail`, and often `timestamp` and `path`; validation errors include an `errors` map.

---

## Design Patterns

- **Layered architecture** — Controller → Service → Repository.
- **DTOs** — Request/response records separate from entities.
- **Global exception handling** — `@RestControllerAdvice` + `ProblemDetail`.
- **Domain exceptions** — `ResourceNotFoundException`, `ConflictException` for clear HTTP semantics.
- **JPA entities** — `BaseEntity` for id, version, and audit fields; equals/hashCode based on id.

---

## Future Improvements

- Drop enrollment (PATCH or DELETE) and optional cancel/withdraw flow.
- Pagination and filtering for list endpoints (e.g. students, courses, offerings).
- Optional H2 file persistence or switch to PostgreSQL for production.
- Authentication/authorization (e.g. Spring Security).
- Rate limiting and API versioning.

---

## License

See repository license file.
