# 🛠️  Airxelerate Inventory Solution
This is the backend service of the **Flight Management App**, built with **Spring Boot**.  
It provides secure REST APIs to manage flights and users using JWT authentication.

---
## 📦 Tech Stack

- Java 21
- Spring Boot 3.x
- Spring Security (JWT)
- PostgreSQL
- JPA / Hibernate
- MapStruct
- Flyway
- Maven

---
## 📁 Project Structure

```bash
├── config/        # Configuration classes (e.g., security, application settings)
├── domain/        # Domain model and business logic entities
├── dto/           # Data Transfer Objects used for API requests/responses
├── enumeration/   # Enums used across the application
├── exception/     # Custom exceptions and error handling classes
├── mapper/        # Mappers to convert between entities and DTOs
├── repository/    # Spring Data JPA repositories for persistence
├── resource/      # REST controllers / web layer exposing APIs
├── service/       # Application services implementing business use cases
├── utils/         # Utility classes (helpers, formatters, etc.)
└── pom.xml        # Parent Maven build file
```
---

## 📌 Features

- ✅ Flight CRUD (create, read, delete)
- 🔐 JWT Authentication (create new user / login)
- 🚫 Secure API endpoints
- 🧠 Clean code structure
- 🧪 Unit-tested service layer ( src/test )
- 📜 Flyway DB migrations
- 🌍 Custom error messages (`message.properties`)
- 💬 Centralized exception handling

---
## 📡 API Endpoints

### 🔐 Authentication

| Method | Endpoint     | Description                  |
|--------|--------------|------------------------------|
| POST   | `/api/users` | create new user              |
| POST   | `/auth/login` | Authenticate user & return JWT |

### 📦 Flight Management

| Method | Endpoint                          | Description             |
|--------|-----------------------------------|-------------------------|
| DELETE | `/api/flights/number/{flightNumber}`    | Delete flight by number |
| DELETE | `/api/flights/{id}`               | Delete flight by ID        |
| GET    | `/api/flights/page`               | Get flights page        |
| GET    | `/api/flights/all`                | List all flights        |
| POST   | `/api/flights`                    | Create a new flight     |
| GET    | `/api/flights/by-id/{id}`         | Get flight by id        |
| GET    | `/api/flights/by-number/{flightNumber}` | Get flight by number    |

> All endpoints (except `/auth/**, /api/users`) require authentication.
