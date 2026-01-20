# Mini Task Manager API

Simple REST API for managing tasks.  
Project created as a portfolio backend application using Java and Spring Boot.

## What is implemented

- REST API (CRUD)
- Task statuses: NEW, IN_PROGRESS, DONE
- Filtering tasks by status
- Centralized error handling
- Validation of request data
- Unit and controller tests (JUnit, Mockito, MockMvc)
- Postman collection for full API testing

## Tech stack

- Java 17
- Spring Boot
- Maven
- Spring Web
- Spring Validation
- JUnit 5, Mockito
- Postman

## API overview

- `POST /tasks` — create task
- `GET /tasks` — get all tasks
- `GET /tasks?status=DONE` — filter by status
- `GET /tasks/{id}` — get task by id
- `PUT /tasks/{id}` — update task
- `DELETE /tasks/{id}` — delete task
- `DELETE /tasks` — delete all tasks  

Postman

Postman collection and environment files are located in the postman/ directory.
They cover all endpoints and error scenarios.