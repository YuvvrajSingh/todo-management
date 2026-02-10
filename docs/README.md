#  Todo Management API

A RESTful API for managing todos built with Spring Boot, featuring JWT authentication, PostgreSQL database, and comprehensive CRUD operations.

##  Features

- **CRUD Operations**: Create, read, update, and delete todos
- **JWT Authentication**: Secure endpoints with JSON Web Token authentication
- **PostgreSQL Database**: Persistent storage with JPA/Hibernate
- **Input Validation**: Request validation using Spring Boot Validation
- **Exception Handling**: Global exception handling with custom exceptions
- **RESTful Design**: Clean REST API architecture

##  Tech Stack

- **Framework**: Spring Boot 3.5.9
- **Language**: Java 17
- **Database**: PostgreSQL
- **Security**: Spring Security + JWT (JJWT 0.11.5)
- **ORM**: Spring Data JPA
- **Build Tool**: Maven
- **Testing**: Spring Boot Test + MockMvc

##  Prerequisites

- Java 17 or higher
- PostgreSQL database
- Maven (or use included Maven wrapper)

## ⚙️ Configuration

Create an `application.properties` file in `src/main/resources/` with your database configuration:

```properties
# Database Configuration
spring.datasource.url=jdbc:postgresql://localhost:5432/tododb
spring.datasource.username=your_username
spring.datasource.password=your_password

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect

# Server Configuration
server.port=8080
```

## 🚀 Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/YuvvrajSingh/todo-management.git
cd todo-management
```

### 2. Set up PostgreSQL database

```sql
CREATE DATABASE tododb;
```

### 3. Run the application

Using Maven wrapper:

```bash
./mvnw spring-boot:run
```

Or using Maven:

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## 📚 API Endpoints

### Authentication

#### Login
```http
POST /auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "password"
}
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

> **Note**: Currently using hardcoded credentials (admin/password) for demonstration purposes.

### Todo Operations

All todo endpoints require JWT authentication. Include the token in the Authorization header:

```
Authorization: Bearer <your_jwt_token>
```

#### Create Todo
```http
POST /todos
Content-Type: application/json
Authorization: Bearer <token>

{
  "title": "Buy groceries",
  "description": "Milk, eggs, bread"
}
```

#### Get All Todos
```http
GET /todos
Authorization: Bearer <token>
```

#### Get Todo by ID
```http
GET /todos/{id}
Authorization: Bearer <token>
```

#### Update Todo
```http
PUT /todos/{id}
Content-Type: application/json
Authorization: Bearer <token>

{
  "title": "Updated title",
  "description": "Updated description",
  "completed": true
}
```

#### Delete Todo
```http
DELETE /todos/{id}
Authorization: Bearer <token>
```

## 📦 Project Structure

```
src/main/java/com/yuvraj/todoapp/
├── controller/          # REST controllers
│   ├── AuthController.java
│   └── TodoController.java
├── dto/                 # Data Transfer Objects
│   ├── CreateTodoRequest.java
│   ├── UpdateTodoRequest.java
│   └── TodoResponse.java
├── model/              # JPA entities
│   └── Todo.java
├── repository/         # Data access layer
│   └── TodoRepository.java
├── service/            # Business logic
│   └── TodoService.java
├── security/           # Security configuration
│   ├── JwtAuthFilter.java
│   ├── JwtUtil.java
│   └── SecurityConfig.java
├── exception/          # Exception handling
│   ├── GlobalExceptionHandler.java
│   └── TodoNotFoundException.java
└── TodoappApplication.java
```

## 🧪 Testing

Run tests using:

```bash
./mvnw test
```

Or:

```bash
mvn test
```

## 📝 Todo Model

```java
{
  "id": 1,
  "title": "Todo title",
  "description": "Todo description",
  "completed": false,
  "createdAt": "2026-02-10T10:30:00Z",
  "updatedAt": "2026-02-10T10:30:00Z"
}
```

## 🔒 Security

- JWT tokens expire after 1 hour
- Passwords should be hashed (planned enhancement)
- Use HTTPS in production
- Keep JWT secret key secure (externalize configuration)

##  Author

**Yuvvraj Singh**
- GitHub: [@YuvvrajSingh](https://github.com/YuvvrajSingh)


- Spring Boot documentation
- Spring Security documentation
- JJWT library for JWT implementation
