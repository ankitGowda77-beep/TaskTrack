
# TaskTrack – Task Management REST API

TaskTrack is a RESTful Task Management API built using Java and Spring Boot. It allows users to create, retrieve, update, delete, and manage tasks with MySQL database integration.

## Tech Stack

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- JUnit 5
- Mockito
- MockMvc
- Swagger / OpenAPI
- Spring Boot Actuator

## Features

- Complete CRUD operations for tasks.
- Update task status using PATCH.
- Input validation for task titles.
- Validation of task status and priority.
- Centralized exception handling.
- MySQL database integration using Spring Data JPA.
- Automatic creation and update timestamps.
- Interactive API documentation using Swagger UI.
- Application health monitoring using Spring Boot Actuator.
- Unit and controller testing.

## Task Properties

| Field | Description |
|---|---|
| id | Unique task ID |
| title | Task title |
| description | Task details |
| status | Pending, In Progress, Completed |
| priority | Low, Medium, High |
| dueDate | Task deadline |
| createdAt | Creation timestamp |
| updatedAt | Last update timestamp |

## REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/tasks` | Create a task |
| GET | `/api/tasks` | Retrieve all tasks |
| GET | `/api/tasks/{id}` | Retrieve task by ID |
| PUT | `/api/tasks/{id}` | Update a task |
| PATCH | `/api/tasks/{id}/status` | Update task status |
| DELETE | `/api/tasks/{id}` | Delete a task |

## Swagger Documentation

After starting the application, access:

`http://localhost:8080/swagger-ui/index.html`

## Actuator Monitoring

Health endpoint:

`http://localhost:8080/actuator/health`

Application information:

`http://localhost:8080/actuator/info`

## Run Locally

### 1. Clone the repository

```bash
git clone https://github.com/ankitGowda77-beep/TaskTrack.git
cd TaskTrack
```

### 2. Configure MySQL

Create a MySQL database:

```sql
CREATE DATABASE tasktrack_db;
```

### 3. Set database password

In Windows PowerShell:

```powershell
$env:DB_PASSWORD="YOUR_MYSQL_PASSWORD"
```

### 4. Start the application

```powershell
.\mvnw.cmd spring-boot:run
```

Application runs at:

`http://localhost:8080`

## Run Tests

```powershell
.\mvnw.cmd clean test
```

The project currently includes 17 passing automated tests covering service logic, controller endpoints, and application context.

## Author

**Ankith Gowda H J**

GitHub: [ankitGowda77-beep](https://github.com/ankitGowda77-beep)
