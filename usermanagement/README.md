# User Management System

A Spring Boot REST API for managing users, roles, and departments.

## Features

- User management with UUID-based IDs
- Role and Department management
- User-Role (Many-to-Many) relationships
- User-Department (Many-to-One) relationships
- Pagination support for user listing
- Soft delete functionality
- Timestamp tracking (createdAt, updatedAt)
- Account management (enabled, locked status)
- PostgreSQL database integration

## Technology Stack

- Spring Boot 4.0.0
- Spring Data JPA
- Hibernate 7.1.8
- PostgreSQL
- Java 17+
- Maven 3

## Project Structure

```
src/main/java/com/example/usermanagement/
├── controller/          # REST API endpoints (3 controllers)
├── service/             # Business logic (3 services)
├── model/               # JPA entities (3 models)
├── repository/          # Data access (3 repositories)
├── dto/                 # Request/Response objects (2 DTOs)
└── UserManagementApplication.java
```

## REST API Endpoints

### User Endpoints (5)
- `POST /api/users` - Create new user
- `GET /api/users` - Get all users (paginated)
- `GET /api/users/{id}` - Get user by ID
- `PUT /api/users/{id}` - Update user
- `DELETE /api/users/{id}` - Delete user

### Role Endpoints (5)
- `POST /api/roles` - Create new role
- `GET /api/roles` - Get all roles
- `GET /api/roles/{id}` - Get role by ID
- `PUT /api/roles/{id}` - Update role
- `DELETE /api/roles/{id}` - Delete role

### Department Endpoints (5)
- `POST /api/departments` - Create new department
- `GET /api/departments` - Get all departments
- `GET /api/departments/{id}` - Get department by ID
- `PUT /api/departments/{id}` - Update department
- `DELETE /api/departments/{id}` - Delete department

## Setup & Configuration

### Prerequisites
- Java 17+
- PostgreSQL

### Database Setup
```sql
CREATE DATABASE user_management;
```

### Configuration
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/user_management
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect
```

## Build & Run

### Build
```bash
mvn clean package
```

### Run
```bash
java -jar target/UserManagement-0.0.1-SNAPSHOT.jar
```

The application will start on `http://localhost:8080`

## Testing

Run tests:
```bash
mvn test
```

The project includes a basic Spring Boot test for context loading.
