# 🎓 Spring Boot CRUD Operation — Student Management API

A clean, production-style **CRUD REST API** built with **Spring Boot 4**, **Spring Data JPA**, and **MySQL**, demonstrating layered architecture (Controller → Service → Repository) with support for both **hard delete** and **soft delete**.

This project is designed as a solid reference implementation of RESTful CRUD principles in Java — proper HTTP status codes, clean separation of concerns, and predictable API contracts.

---

## 📌 Table of Contents

- [Features](#-features)
- [Tech Stack](#-tech-stack)
- [Project Architecture](#-project-architecture)
- [Getting Started](#-getting-started)
- [Configuration](#-configuration)
- [API Reference](#-api-reference)
- [Architecture & Implementation Document](#-architecture--implementation-document)
- [Future Improvements](#-future-improvements)
- [License](#-license)

---

## ✨ Features

- ✅ Full CRUD operations for `Student` resources
- ✅ Soft delete support (records are flagged, not physically removed)
- ✅ Hard delete support (permanent removal)
- ✅ Layered architecture — Controller / Service / Repository
- ✅ Spring Data JPA with derived query methods
- ✅ MySQL persistence with auto schema sync (`ddl-auto=update`)
- ✅ Meaningful HTTP status codes (`201`, `302`, `404`, `200`)

---

## 🛠 Tech Stack

| Layer          | Technology                          |
|----------------|--------------------------------------|
| Language        | Java 21                              |
| Framework       | Spring Boot 4.1.0                    |
| Data Access     | Spring Data JPA / Hibernate          |
| Database        | MySQL                                |
| Build Tool      | Maven                                |
| API Style       | REST (JSON)                          |

---

## 🏗 Project Architecture

```
com.example.SpringBootCRUDOperation
│
├── Controller/
│   └── StudentController.java     # REST endpoints — handles HTTP requests/responses
│
├── Service/
│   └── StudentService.java        # Business logic layer
│
├── Repository/
│   └── StudentRepository.java     # Spring Data JPA repository interface
│
├── Entity/
│   └── Student.java               # JPA entity / database model
│
└── SpringBootCrudOperationApplication.java   # Application entry point
```

The application follows a classic **three-tier layered architecture**:

1. **Controller Layer** — Exposes REST endpoints and handles request/response mapping.
2. **Service Layer** — Encapsulates business rules (e.g., defaulting `deleted = false`, merging update fields).
3. **Repository Layer** — Handles persistence via Spring Data JPA, including custom derived queries filtered by `deleted` status.

> 📄 For a deeper dive into design decisions, data flow diagrams, and implementation rationale, see the [Architecture & Implementation Document](#-architecture--implementation-document) section below.

---

## 🚀 Getting Started

### Prerequisites

- Java 21+
- Maven 3.9+
- MySQL 8+ running locally

### 1. Clone the repository

```bash
git clone https://github.com/<your-username>/SpringBootCRUDOperation.git
cd SpringBootCRUDOperation
```

### 2. Create the database

```sql
CREATE DATABASE student_crud_db;
```

### 3. Configure `application.properties`

See the [Configuration](#-configuration) section below.

### 4. Build and run

```bash
mvn clean install
mvn spring-boot:run
```

The application will start on `http://localhost:8080` by default.

---

## ⚙️ Configuration

Update `src/main/resources/application.properties` with your local MySQL credentials:

```properties
spring.application.name=SpringBootCRUDOperation

spring.datasource.url=jdbc:mysql://localhost:3306/student_crud_db
spring.datasource.username=root
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

> ⚠️ **Note:** For production, avoid `ddl-auto=update` and never commit real credentials. Use environment variables or a secrets manager instead.

---

## 📡 API Reference

Base URL: `/api/students`

| Method | Endpoint            | Description                     | Success Status |
|--------|----------------------|----------------------------------|-----------------|
| POST   | `/create`            | Create a new student             | `201 Created`   |
| GET    | `/get?id={id}`       | Get a single student by ID       | `302 Found`     |
| GET    | `/getAll`            | Get all active students          | `302 Found`     |
| PUT    | `/update?id={id}`    | Update an existing student       | `302 Found`     |
| DELETE | `/delete?id={id}`    | Permanently delete a student     | `200 OK`        |
| PATCH  | `/delete-soft?id={id}` | Soft-delete (flag) a student   | `200 OK`        |

### Example — Create Student

**Request**
```http
POST /api/students/create
Content-Type: application/json

{
  "name": "John Doe",
  "email": "john.doe@example.com",
  "age": 21,
  "rollNo": 101,
  "subject": "Computer Science"
}
```

**Response `201 Created`**
```json
{
  "id": 1,
  "name": "John Doe",
  "email": "john.doe@example.com",
  "age": 21,
  "rollNo": 101,
  "subject": "Computer Science",
  "deleted": false
}
```

### Example — Get All Students

**Request**
```http
GET /api/students/getAll
```

**Response `302 Found`**
```json
[
  {
    "id": 1,
    "name": "John Doe",
    "email": "john.doe@example.com",
    "age": 21,
    "rollNo": 101,
    "subject": "Computer Science",
    "deleted": false
  }
]
```

### Example — Soft Delete Student

**Request**
```http
PATCH /api/students/delete-soft?id=1
```

**Response `200 OK`**
```
Record Deleted successfully
```

---

## 📄 Architecture & Implementation Document

A detailed **Architecture & Implementation PDF** — covering system design, data flow diagrams, request lifecycle, and design decisions — is available below.

📎 **[Simple CRUD operations (PDF)]([./docs/architecture-and-implementation.pdf](https://github.com/mahbuburrahman21/CRUD-operation-in-SpringBoot-MySQL/blob/541a9f6280afdbbda9811b29d402820307906826/docs/CRUD%20operation%20%2B%20Client%20Server%20Architecture.pdf))**
📎 **[Include soft delete (PDF)]([[./docs/architecture-and-implementation.pdf](https://github.com/mahbuburrahman21/CRUD-operation-in-SpringBoot-MySQL/blob/541a9f6280afdbbda9811b29d402820307906826/docs/CRUD%20operation%20%2B%20Client%20Server%20Architecture.pdf](https://github.com/mahbuburrahman21/CRUD-operation-in-SpringBoot-MySQL/blob/541a9f6280afdbbda9811b29d402820307906826/docs/Include%20Soft-Delete%20in%20CRUD.pdf)))**

> Place your PDF file inside a `docs/` folder at the project root and name it `architecture-and-implementation.pdf`, or update the link above to match your file's name/location.

```
project-root/
└── docs/
    └── architecture-and-implementation.pdf
```

---

## 🔭 Future Improvements

- [ ] Add DTOs to decouple API contracts from JPA entities
- [ ] Add global exception handling (`@ControllerAdvice`)
- [ ] Add request validation (`@Valid`, Bean Validation)
- [ ] Add pagination and sorting to `getAll` endpoint
- [ ] Add Swagger/OpenAPI documentation
- [ ] Add unit and integration tests
- [ ] Externalize sensitive configuration via environment variables

---

## 📜 License

This project is open-source and available under the [MIT License](LICENSE).

---

<p align="center">Built with ☕ and Spring Boot</p>
