# TaskTrack – Task Management REST API

A RESTful Task Management API built using Java and Spring Boot. TaskTrack provides APIs to create, retrieve, update, manage task statuses, and delete tasks, with PostgreSQL database integration.

## 🚀 Live Deployment

- **Live API:** https://tasktrack-api-43a4.onrender.com
- **Swagger API Documentation:** https://tasktrack-api-43a4.onrender.com/swagger-ui/index.html
- **Health Check:** https://tasktrack-api-43a4.onrender.com/actuator/health

## 🛠️ Tech Stack

- **Language:** Java 21
- **Framework:** Spring Boot
- **ORM:** Spring Data JPA, Hibernate
- **Database:** PostgreSQL (Neon)
- **Testing:** JUnit 5, Mockito, H2
- **API Documentation:** Swagger / OpenAPI
- **Build Tool:** Maven
- **Deployment:** Render
- **Version Control:** Git and GitHub

## ✨ Features

- Create new tasks.
- Retrieve all tasks.
- Retrieve individual tasks by ID.
- Update existing task details.
- Update task status independently.
- Delete tasks.
- Input validation using Jakarta Validation.
- Global exception handling.
- Automatic creation and updating of timestamps.
- PostgreSQL database integration.
- API documentation using Swagger UI.
- Health monitoring using Spring Boot Actuator.

## 📡 REST API Endpoints

Base URL:

`https://tasktrack-api-43a4.onrender.com`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/tasks` | Create a new task |
| GET | `/api/tasks` | Retrieve all tasks |
| GET | `/api/tasks/{id}` | Retrieve task by ID |
| PUT | `/api/tasks/{id}` | Update task details |
| PATCH | `/api/tasks/{id}/status` | Update task status |
| DELETE | `/api/tasks/{id}` | Delete a task |

## 📝 Sample Request

### Create Task – POST `/api/tasks`

```json
{
  "title": "Learn Spring Boot",
  "description": "Build REST APIs using Spring Boot",
  "status": "Pending",
  "priority": "High",
  "dueDate": "2026-12-28"
}
```

### Update Task Status – PATCH `/api/tasks/{id}/status`

```json
{
  "status": "Completed"
}
```

### Supported Values

- **Status:** Pending, In Progress, Completed
- **Priority:** Low, Medium, High

## 🏗️ Project Architecture

The application follows a layered architecture:

- **Controller Layer:** Handles HTTP requests and API responses.
- **Service Layer:** Contains business logic.
- **Repository Layer:** Handles database operations using Spring Data JPA.
- **Entity Layer:** Defines task data and database mapping.
- **Exception Layer:** Handles validation errors and application exceptions.

## 🧪 Testing

- 17 automated tests passed locally.
- Tested all six REST API operations on the live Render deployment.
- Verified successful PostgreSQL connectivity.
- Tested API endpoints using Swagger UI.
- Verified application health through Spring Boot Actuator.

### Live API Test Results

| Operation | HTTP Response | Result |
|---|---:|---|
| Create Task | 201 | Passed |
| Get All Tasks | 200 | Passed |
| Get Task by ID | 200 | Passed |
| Update Task | 200 | Passed |
| Update Task Status | 200 | Passed |
| Delete Task | 204 | Passed |

## ⚙️ Run Locally

### 1. Clone the repository

```bash
git clone https://github.com/ankitGowda77-beep/TaskTrack.git
```

### 2. Navigate to the project

```bash
cd TaskTrack
```

### 3. Configure environment variables

Configure the following environment variables for your PostgreSQL database:

```text
DB_URL=jdbc:postgresql://localhost:5432/tasktrack_db
DB_USERNAME=your_database_username
DB_PASSWORD=your_database_password
```

Use your own database credentials. Never commit passwords or secrets to GitHub.

### 4. Run the application

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

The application runs at:

`http://localhost:8080`

### 5. Access Swagger UI

`http://localhost:8080/swagger-ui/index.html`

## ☁️ Deployment

The application is deployed on Render and uses Neon PostgreSQL as its cloud database.

Environment variables are configured securely in the Render dashboard.

## 👨‍💻 Author

**Ankith Gowda H J**

- **GitHub:** https://github.com/ankitGowda77-beep
- **Portfolio:** https://ankitgowda77-beep.github.io/

---

⭐ If you find this project useful, feel free to explore the repository and its API documentation.
