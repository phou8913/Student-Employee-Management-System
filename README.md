# Student and Employee Management System

A backend management system built with Java, Spring Boot, MyBatis, and MySQL for managing students, employees, departments, classes, and institutional records.

The project demonstrates enterprise application development, RESTful API design, dynamic SQL, transaction management, JWT authentication, aspect-oriented programming, and cloud storage integration.

## Tech Stack

| Category | Technologies |
|---|---|
| Language | Java 17 |
| Backend | Spring Boot 3.5.6, Spring MVC |
| Persistence | MyBatis 3.0.5, MySQL |
| Authentication | JWT, Servlet Filters |
| Pagination | PageHelper |
| Logging | Spring AOP, SLF4J, Logback |
| Cloud Storage | Alibaba Cloud OSS |
| Monitoring | Spring Boot Actuator |
| Deployment | Docker, Nginx |
| Build Tools | Maven |
| Version Control | Git, GitHub |

## Key Features

### Employee Management

- Create, retrieve, update, and delete employee records.
- Manage employee profiles and employment history.
- Search and filter employees using multiple query conditions.
- Support server-side pagination and batch deletion.
- Maintain consistency between employee records and employment history through transaction management.

### Student Management

- Create, update, and delete student records.
- Search and filter student information with pagination.
- Manage student enrollment and class assignments.
- Record student disciplinary violations and associated scores.
- Support batch deletion of student records.

### Department and Class Management

- Create, update, retrieve, and delete departments and classes.
- Manage organizational and academic structures.
- Provide department and class information to other application modules.

### Authentication

- Generate JWT tokens upon successful login.
- Implement token validation through Servlet filters.
- Return unauthorized responses for invalid or missing tokens.
- Use ThreadLocal to associate employee identity with request processing.

### Data Reporting and Analytics

- Generate employee job distribution reports.
- Analyze employee gender distribution.
- Generate student education-level statistics.
- Calculate student enrollment by class.
- Provide structured reporting data through RESTful APIs.

### Operation Logging

- Implement annotation-based operation logging using Spring AOP.
- Capture operator information, operation timestamps, method parameters, return values, and execution time.
- Store operation records in MySQL for auditing and troubleshooting.
- Provide paginated access to operation logs.

### Cloud File Storage

- Integrate Alibaba Cloud Object Storage Service (OSS).
- Support multipart file uploads.
- Use cloud object storage for uploaded application assets.

## System Architecture

The application follows a layered architecture that separates HTTP request handling, business logic, and database operations.

**Client / Web Interface**

↓

**Nginx**

↓

**Spring Boot REST Controllers**

↓

**Service Layer**

↓

**MyBatis Mapper Layer**

↓

**MySQL Database**

Cross-cutting components:

- JWT authentication and request filtering
- Spring AOP operation logging
- Global exception handling
- Transaction management
- Cloud storage integration

## REST API Overview

| Module | Endpoint | Functionality |
|---|---|---|
| Authentication | `/login` | User login and JWT generation |
| Employees | `/emps` | Employee CRUD, filtering, and pagination |
| Students | `/students` | Student CRUD and record management |
| Departments | `/depts` | Department management |
| Classes | `/clazzs` | Class management |
| Reports | `/report/*` | Statistical reports and analytics |
| Operation Logs | `/log/page` | Paginated operation logs |
| File Upload | `/upload` | Cloud file uploads |

## Engineering Highlights

### Layered Architecture

Separates controllers, services, mapper interfaces, and domain models to reduce coupling and improve maintainability.

### Dynamic SQL and Pagination

Uses MyBatis XML mappings to construct conditional SQL queries based on search parameters. Integrates PageHelper for server-side pagination and structured paginated responses.

### Transaction Management

Uses Spring's `@Transactional` annotation to coordinate related database operations, including employee information and employment history updates.

### Aspect-Oriented Programming

Implements reusable operation logging through custom annotations and AOP advice, separating logging concerns from core business logic.

### Global Exception Handling

Uses `@RestControllerAdvice` and `@ExceptionHandler` to centralize exception handling and provide consistent application-level error responses, including duplicate-key errors.

### Batch Database Operations

Supports batch insertion and deletion of related records, reducing repetitive database operations.

### JWT Authentication

Implements token generation, token parsing, and request-level authentication without relying on server-side login sessions for JWT-based requests.

## Project Structure

- `tlias-web-management/`
  - `pom.xml` — Maven dependencies and build configuration
  - `src/main/java/com/ph/`
    - `controller/` — REST API endpoints
    - `service/` — business logic interfaces and implementations
    - `mapper/` — MyBatis data access interfaces
    - `pojo/` — domain models and request/response objects
    - `filter/` — HTTP request filters
    - `interceptor/` — request interceptor implementations
    - `aop/` — aspect-oriented operation logging
    - `anno/` — custom annotations
    - `exception/` — centralized exception handling
    - `config/` — application configuration
    - `utils/` — JWT, cloud storage, and other utilities
  - `src/main/resources/`
    - `application.yml` — application configuration
    - `logback.xml` — logging configuration
    - `com/ph/mapper/` — MyBatis XML mappings
  - `src/test/` — application and utility tests

## Getting Started

### Prerequisites

- Java 17
- Maven
- MySQL
- Nginx (for the web interface)
- Alibaba Cloud OSS credentials (for file uploads)

### Clone the Repository

`git clone https://github.com/phou8913/Student-Employee-Management-System.git`

`cd Student-Employee-Management-System/tlias-web-management`

### Configure the Database

Prepare the required MySQL database and tables, then configure the database connection in `src/main/resources/application.yml`.

Database credentials and JWT signing keys should be supplied securely rather than committed to source control.

### Run the Backend

`mvn clean package`

`mvn spring-boot:run`

The Spring Boot backend uses port 8080 by default.

### Web Interface

Start Nginx with the corresponding frontend assets and reverse proxy configuration.

The original web interface setup is accessible at:

http://localhost:90/

The frontend assets, Nginx configuration, and database initialization scripts must be prepared separately.

### Cloud Storage Configuration

Configure Alibaba Cloud OSS and provide the required credentials through environment variables to enable file uploads.

## Future Improvements

- Externalize application credentials and JWT signing keys.
- Strengthen password storage and authentication security.
- Expand automated unit and integration testing.
- Add comprehensive API documentation using OpenAPI and Swagger.
- Introduce database migration scripts.
- Add reproducible Docker Compose deployment configuration.
- Implement CI/CD pipelines and automated quality checks.

## Author

**Piao Hou**

Computer Science — Kennesaw State University

- GitHub: https://github.com/phou8913
- LinkedIn: https://www.linkedin.com/in/piaohou/
---

<br>
<br>
<br>
<br>
<br>
<br>
<br>
1.Start SpringBoot
<img width="1910" height="1143" alt="image" src="https://github.com/user-attachments/assets/c9fb2b30-e092-4fdc-a467-20aaef1ba6e9" />  

2. Start nginx
<img width="795" height="434" alt="image" src="https://github.com/user-attachments/assets/275bc10d-81c8-4b2d-9423-cc9201fd024a" />

3. http://localhost:90/  
NOT localhost:8080!!!
<img width="1404" height="796" alt="image" src="https://github.com/user-attachments/assets/37373c13-385b-401d-92c4-17ff1313ac72" />  

---

You can also use docker
<img width="1484" height="849" alt="image" src="https://github.com/user-attachments/assets/20deb524-04c4-48fa-8f00-314c041b255d" />  
Then access //localhost:90/

Try  
···
http://localhost
···
