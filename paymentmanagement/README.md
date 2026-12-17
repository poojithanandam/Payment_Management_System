HttpStatus.OK = 200
HttpStatus.CREATED = 201
HttpStatus.BAD_REQUEST = 400
HttpStatus.NOT_FOUND = 404
HttpStatus.CONFLICT = 409
HttpStatus.INTERNAL_SERVER_ERROR = 500


# Payment Management System

A RESTful backend application built using Java and Spring Boot to manage employee information and their payment records. The application provides CRUD operations, request validation, and centralized exception handling.

## Technologies Used

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Gradle
- REST APIs
- Bean Validation
- Postman

## Features

### Employee Management
- Create a new employee.
- Retrieve all employees.
- Retrieve employee details by ID.
- Update employee details.
- Partially update employee details.
- Delete an employee.

### Payment Management
- Create a payment for an employee.
- Automatically generate a unique transaction ID.
- Retrieve all payments.
- Retrieve payment details by ID.
- Update payment details.
- Partially update payment details.
- Delete a payment.
- Maintain payment statuses: PENDING, SUCCESS, FAILED.

### Exception Handling
- Custom exceptions.
- Global exception handling using `@RestControllerAdvice`.
- Standardized error responses.
- Handles resource not found and request validation errors.

### Validation
- Request validation using `@Valid`.
- Bean Validation annotations such as `@NotBlank`, `@Email`, `@NotNull`, and `@Positive`.
- Custom validation messages.

## Project Structure

```text
paymentmanagement/
│
├── src/main/java/com/payments/paymentmanagement/
│   │
│   ├── Controller/
│   ├── Service/
│   ├── Repository/
│   ├── Entity/
│   ├── DTOs/
│   │   ├── Request/
│   │   └── Response/
│   ├── Exception/
│   │   └── Custom/
│   │
│   └── PaymentmanagementApplication.java
│
├── src/main/resources/
│   └── application.properties
│
├── build.gradle
└── README.md
```

## Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE payment_management;
```

Configure your database connection in `application.properties`:

```properties
spring.application.name=paymentmanagement

spring.datasource.url=jdbc:mysql://localhost:3306/payment_management
spring.datasource.username=${username}
spring.datasource.password=${password}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Set your database credentials as environment variables before running the application.

For Windows PowerShell:

```powershell
$env:username="root"
$env:password="your_password"
```

## Running the Application

Clone the repository:

```bash
git clone <your-repository-url>
```

Navigate to the project directory:

```bash
cd paymentmanagement
```

Run the application:

```bash
.\gradlew.bat bootRun
```

The application starts at:

```text
http://localhost:8080
```

Documentation	URL
Swagger UI	http://localhost:8080/swagger-ui/index.html
OpenAPI JSON	http://localhost:8080/v3/api-docs

## API Endpoints

### Employee APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/employees` | Create employee |
| GET | `/api/v1/employees` | Get all employees |
| GET | `/api/v1/employees/{id}` | Get employee by ID |
| PUT | `/api/v1/employees/{id}` | Update employee |
| PATCH | `/api/v1/employees/{id}` | Partially update employee |
| DELETE | `/api/v1/employees/{id}` | Delete employee |

### Payment APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/v1/payments` | Create payment |
| GET | `/api/v1/payments` | Get all payments |
| GET | `/api/v1/payments/{id}` | Get payment by ID |
| PUT | `/api/v1/payments/{id}` | Update payment |
| PATCH | `/api/v1/payments/{id}` | Partially update payment |
| DELETE | `/api/v1/payments/{id}` | Delete payment |

## Payment Status

Payments support the following statuses:

- `pending`
- `success`
- `failed`

## Testing

All REST APIs can be tested using Postman.

Base URL:

```text
http://localhost:8080/api/v1
```

For POST, PUT and PATCH requests, use JSON request bodies with the `Content-Type: application/json` header.

## Future Enhancements

- Salary payment calculation.
- Payment retry functionality.
- Pagination and sorting.
- Payment filtering.
- Logging.
- Unit testing using JUnit and Mockito.
- API documentation using Swagger.
- Authentication and authorization using Spring Security and JWT.
- Dockerization and deployment.

## Author

Poojitha
