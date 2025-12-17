# Task API (Spring Boot)

This Task API is a small backend service that manages tasks via a REST interface.
It provides endpoints to create, retrieve, update, and delete tasks.
Such APIs are typically used by frontends, mobile apps, or other services to store and manage data in a central and consistent way.

This project serves as a learning and demonstration project showcasing Java, Spring Boot, and RESTful backend development.

---

## Features

* Create, read, update, and delete tasks (CRUD)
* REST API with JSON payloads
* Server-side validation (e.g. empty titles are rejected)
* Centralized exception handling
* In-memory storage (easily extendable to a database)

---

## Tech Stack

* Java 17 
* Spring Boot 3.5.8
* Spring Web (REST)
* Jakarta Validation
* Maven

---

## Running the Application

### Prerequisites

* Java 17
* Maven (or Maven Wrapper)

### Start

```bash
./mvnw spring-boot:run
```

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The application will start on:
👉 **[http://localhost:8080](http://localhost:8080)**

---

## Health Check

```text
GET /health
```

Response:

```text
ok
```

---

## API Endpoints

### Create a Task

**POST** `/tasks`

#### PowerShell (Invoke-RestMethod)

```powershell
Invoke-RestMethod -Method Post `
  -Uri "http://localhost:8080/tasks" `
  -ContentType "application/json" `
  -Body '{"title":"first task"}'
```

#### Git Bash (curl)

```bash
curl -X POST http://localhost:8080/tasks \
  -H "Content-Type: application/json" \
  -d '{"title":"first task"}'
```

---

### Get All Tasks

**GET** `/tasks`

#### PowerShell

```powershell
Invoke-RestMethod -Method Get -Uri "http://localhost:8080/tasks"
```

#### Git Bash

```bash
curl http://localhost:8080/tasks
```

---

### Update a Task

**PUT** `/tasks/{id}`

```powershell
Invoke-RestMethod -Method Put `
  -Uri "http://localhost:8080/tasks/<UUID>" `
  -ContentType "application/json" `
  -Body '{"status":"DONE"}'
```

---

### Delete a Task

**DELETE** `/tasks/{id}`

```powershell
Invoke-RestMethod -Method Delete `
  -Uri "http://localhost:8080/tasks/<UUID>"
```

---

## Project Structure (simplified)

```
com.example.taskapi
├── TaskapiApplication.java
├── health
│   └── HealthController.java
├── task
│   ├── TaskController.java
│   ├── TaskService.java
│   ├── Task.java
│   ├── TaskStatus.java
│   └── dto
│       ├── TaskCreateRequest.java
│       ├── TaskUpdateRequest.java
│       └── TaskResponse.java
└── common
    ├── NotFoundException.java
    └── GlobalExceptionHandler.java
```

---

## Possible Extensions

* Persistence with JPA (H2 / PostgreSQL)
* Docker & docker-compose
* Authentication (JWT / Basic Auth)
* CI pipeline (GitHub Actions)
* Pagination and filtering
* Simple UI layer for task management


---

## Why this project

This project was built to gain hands-on experience with Spring Boot and to better understand how backend services are structured and exposed via REST APIs.
