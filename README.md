# Employee Management System Backend

This is the RESTful backend for the Employee Management System, built using **Spring Boot** and **MySQL**. It provides secure API endpoints to manage employees, departments, and salaries.

## 🛠️ Technology Stack
* **Java 17**
* **Spring Boot 3.2.0**
* **Spring Security & JWT** (JSON Web Tokens) for authentication
* **Spring Data JPA / Hibernate** for ORM
* **MySQL** database
* **Maven** for build automation

## 🚀 Getting Started

### Prerequisites
* Java 17 or higher
* MySQL Server (running on localhost:3306)
* Maven (optional, wrapper is included)

### Database Setup
The application is configured to automatically create the database if it doesn't exist. 
Before running the application, make sure to update the database credentials in `src/main/resources/application.yml`:
```yaml
spring:
  datasource:
    username: root
    password: <YOUR_MYSQL_PASSWORD>
```

### Running the Application
1. Clone the repository.
2. Open a terminal in the project root folder.
3. Run the following Maven command to start the server:
   ```bash
   ./mvnw spring-boot:run
   ```
4. The server will start on `http://localhost:8085`.

---

## 🔒 API Endpoints

The API is secured using JWT authentication. You must first register and log in to receive a token. Include this token in the `Authorization` header as a Bearer token for all other requests.

### Authentication Endpoints (Public)
* `POST /api/auth/register` - Register a new employee account.
* `POST /api/auth/login` - Authenticate and receive a JWT token.

### Employee Endpoints (Protected)
* `GET /api/employees` - Retrieve all employees.
* `GET /api/employees/{id}` - Retrieve an employee by ID.
* `POST /api/employees` - Add a new employee.
* `PUT /api/employees/{id}` - Update an existing employee.
* `DELETE /api/employees/{id}` - Delete an employee.
* `GET /api/employees/search?name={query}` - Search employees by name.

### Department Endpoints (Protected)
* `GET /api/departments` - Retrieve all departments.
* `GET /api/departments/{id}` - Retrieve a department by ID.
* `POST /api/departments` - Add a new department.
* `PUT /api/departments/{id}` - Update an existing department.
* `DELETE /api/departments/{id}` - Delete a department.

### Salary Endpoints (Protected)
* `GET /api/salaries` - Retrieve all salary records.
* `GET /api/salaries/employee/{employeeId}` - Retrieve salary details by employee ID.
* `POST /api/salaries` - Add a new salary record.
* `PUT /api/salaries/{id}` - Update a salary record.
* `DELETE /api/salaries/{id}` - Delete a salary record.

## 🛡️ Security Features
* **Stateless Authentication**: Uses JWTs without relying on server-side sessions.
* **Password Encryption**: Stores passwords securely using `BCryptPasswordEncoder`.
* **Endpoint Protection**: Blocks unauthorized access to `/api/employees`, `/api/departments`, and `/api/salaries`.
