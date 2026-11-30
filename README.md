# Quantity Measurement Application

### Java 17 | Spring Boot | REST API | Spring Data JPA | H2 Database | JUnit 5

A Java-based Quantity Measurement Application developed through **17 progressive use cases (UC1–UC17)**, evolving from basic object-oriented programming concepts into a Spring Boot RESTful application with database integration.

The application supports **comparison, conversion, addition, subtraction, and division** across multiple measurement categories while demonstrating Core Java, generics, functional programming, exception handling, N-Tier architecture, JDBC, Spring Boot, Spring Data JPA, and automated testing.

---

## 1. Project Overview

The **Quantity Measurement Application** is a system designed to perform mathematical operations and conversions between different units of measurement.

It enables users to compare measurements expressed in different units, convert values, and perform arithmetic while ensuring compatibility between measurement categories.

**Example operations:**

- Compare 1 foot and 12 inches.
- Convert 3 yards into 9 feet.
- Add 1 kilogram and 500 grams.
- Subtract 500 millilitres from 5 litres.
- Divide 24 inches by 2 feet.
- Convert 100°C into 212°F.

The application automatically handles unit conversion, validates measurement compatibility, and calculates results.

Initially developed as a standalone Java application, it progressively evolved into a **Spring Boot backend application exposing REST APIs** with database-backed operation history.

### Project Objectives

- Build a reusable and extensible measurement system.
- Apply object-oriented and generic programming principles.
- Reduce code duplication using interfaces and functional programming.
- Implement a maintainable N-Tier architecture.
- Integrate relational database persistence.
- Expose measurement operations through REST APIs.
- Ensure reliability through automated testing.

---

## 2. Key Features

### Measurement Operations

- Equality comparison between compatible quantities.
- Unit conversion within the same measurement category.
- Addition and subtraction with automatic unit conversion.
- Division of compatible quantities.
- Support for multiple measurement categories.
- Validation of measurement units and input values.
- Prevention of operations between incompatible categories.
- Restrictions on arithmetic involving absolute temperatures.

### Backend Features

- Generic measurement implementation.
- Common measurement interfaces and enums.
- Lambda-based arithmetic operations.
- Custom exception handling.
- Layered architecture and dependency injection.
- DTO-based communication.
- JDBC and Spring Data JPA persistence.
- Measurement operation history.
- RESTful HTTP APIs.
- Centralized exception handling.
- Swagger/OpenAPI documentation.
- Automated unit and integration testing.
- Application monitoring using Spring Boot Actuator.

---

## 3. Supported Measurement Categories

| Measurement Category | Supported Units |
|---|---|
| **Length** | Feet, Inches, Yards, Centimeters |
| **Weight** | Kilogram, Gram |
| **Volume** | Litre, Millilitre, Gallon |
| **Temperature** | Celsius, Fahrenheit, Kelvin |

### Length

Supports equality, conversion, addition, subtraction, and division.

Examples:

```text
1 FOOT = 12 INCHES
1 YARD = 3 FEET
1 FOOT + 12 INCHES = 2 FEET
10 FEET - 6 INCHES = 9.5 FEET
```

### Weight

Supports measurement operations across kilograms and grams.

```text
1 KILOGRAM = 1000 GRAM
1 KILOGRAM + 500 GRAM = 1.5 KILOGRAM
```

### Volume

Supports measurement operations across litres, millilitres, and gallons.

```text
1 LITRE = 1000 MILLILITRE
5 LITRE - 500 MILLILITRE = 4.5 LITRE
```

### Temperature

Supports comparison and conversion between Celsius, Fahrenheit, and Kelvin.

```text
0 CELSIUS = 32 FAHRENHEIT
0 CELSIUS = 273.15 KELVIN
100 CELSIUS = 212 FAHRENHEIT
```

Unlike other measurement categories, **addition, subtraction, and division of absolute temperatures are restricted** to prevent unsupported operations.

---

## 4. Technology Stack

| Technology | Purpose |
|---|---|
| Java 17 | Core application development |
| Maven | Build and dependency management |
| Spring Boot | Backend application framework |
| Spring Web MVC | REST API implementation |
| Spring Data JPA | Database repository abstraction |
| Hibernate | Object-relational mapping |
| H2 Database | Development and testing database |
| JDBC | Direct database connectivity |
| HikariCP | Database connection pooling |
| JUnit 5 | Unit and integration testing |
| Mockito | Dependency mocking |
| MockMvc | REST controller testing |
| Jakarta Bean Validation | Input validation |
| Swagger/OpenAPI | Interactive API documentation |
| Spring Boot Actuator | Health checks and monitoring |
| IntelliJ IDEA | Development environment |
| Git & GitHub | Version control |
| Postman / curl | REST API testing |

---

## 5. Application Architecture

The application follows an **N-Tier architecture**, separating HTTP request handling, business logic, domain models, and data persistence.

### Architecture Diagram

```text
          Client / Postman / Frontend
                     |
                     | HTTP Request
                     v
          +------------------------+
          |   REST Controller      |
          | QuantityRestController |
          +------------------------+
                     |
                     v
          +------------------------+
          |     Service Layer      |
          |  Measurement Services  |
          +------------------------+
                     |
                     v
          +------------------------+
          |    Business Logic      |
          | Quantity<T>            |
          | IMeasurable            |
          | Measurement Enums      |
          +------------------------+
                     |
                     v
          +------------------------+
          |    Repository Layer    |
          |   Spring Data JPA      |
          +------------------------+
                     |
                     v
          +------------------------+
          |     H2 Database        |
          +------------------------+
```

### Layer Responsibilities

**Controller Layer**
- Handles incoming HTTP requests.
- Validates request data.
- Delegates operations to the service layer.
- Returns JSON responses and HTTP status codes.

**Service Layer**
- Coordinates measurement operations.
- Performs business-level validation.
- Delegates calculations to the domain layer.
- Saves operation results and retrieves history.

**Domain / Model Layer**
- Represents measurements and units.
- Handles conversion and arithmetic.
- Enforces measurement compatibility and operation restrictions.

**Repository Layer**
- Stores measurement operations.
- Retrieves historical records.
- Provides filtering and counting operations.
- Uses Spring Data JPA for database access.

**Database Layer**
- Stores measurement values, operation results, and errors.
- Supports operation history and retrieval.

### Example Execution Flow

For an addition request such as:

```text
1 FOOT + 12 INCHES
```

1. The client sends a request to the REST API.
2. The controller receives the request and passes it to the service.
3. The service validates the measurement categories.
4. The domain layer performs unit conversion and addition.
5. The result is calculated as `2 FEET`.
6. The operation is saved to the database.
7. The response is returned to the client.

---

## 6. Core Components

### `IMeasurable`

A common interface implemented by measurement unit enums.

It defines the shared behavior required for unit conversion, measurement identification, and arithmetic support.

### `Quantity<U extends IMeasurable>`

A generic class representing a measurement value and its corresponding unit.

Example:

```java
Quantity<LengthUnit> length =
        new Quantity<>(1.0, LengthUnit.FEET);
```

Core methods include:

- `equals()` — Compares quantities.
- `convertTo()` — Converts between compatible units.
- `add()` — Adds quantities.
- `subtract()` — Subtracts quantities.
- `divide()` — Divides compatible quantities.

### Measurement Enums

The application uses four measurement enums:

- `LengthUnit`
- `WeightUnit`
- `VolumeUnit`
- `TemperatureUnit`

Each enum defines its supported units and conversion logic.

### Functional Programming

Arithmetic logic was refactored using Java functional interfaces and lambda expressions.

This enables reusable implementations of addition, subtraction, and division while reducing repetitive code.

### Exception Handling

Custom exceptions handle situations such as:

- Invalid measurement units.
- Incompatible measurement categories.
- Division by zero.
- Unsupported temperature arithmetic.
- Database operation failures.

UC17 additionally introduces centralized REST exception handling.

---

## 7. Database Integration

Database integration was introduced in UC16 and modernized in UC17.

### UC16 — JDBC Persistence

UC16 introduced database-backed storage using JDBC and H2.

Major features included:

- JDBC connections and connection pooling.
- SQL-based database operations.
- Prepared statements.
- Transaction management.
- Measurement history persistence.
- Querying and filtering stored operations.
- Repository abstraction.

### UC17 — Spring Data JPA

UC17 replaces manual JDBC operations in the REST application's persistence path with Spring Data JPA and Hibernate.

The JPA repository extends:

```java
JpaRepository<QuantityJpaEntity, Long>
```

It provides standard CRUD functionality and supports query methods such as:

```java
findByOperation()
findByFirstMeasurementType()
findByCreatedAtAfter()
findByErrorTrue()
```

### JDBC vs Spring Data JPA

| JDBC | Spring Data JPA |
|---|---|
| Manual SQL queries | Automatically generated standard queries |
| Manual object mapping | ORM-based mapping |
| Explicit JDBC resource management | Spring-managed persistence |
| Manual transaction handling | Declarative transaction support |
| More boilerplate code | Reduced repetitive code |

The application retains the earlier measurement logic while using Spring Data JPA for its Spring Boot API.

---

## 8. REST API Endpoints

UC17 transforms the application into a RESTful backend, allowing clients such as Postman, web applications, and other services to perform measurement operations using HTTP requests.

The APIs accept measurement details as JSON and return structured responses containing calculated results, operation information, or error details.

**Base URL:**

```text
http://localhost:8080/api/v1/quantities
```

### Measurement Operation APIs

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/compare` | Compares two quantities after unit normalization and returns their equality result. |
| POST | `/convert` | Converts a measurement from its original unit into a specified target unit. |
| POST | `/add` | Adds two compatible quantities and returns the sum in the requested unit. |
| POST | `/subtract` | Subtracts one compatible quantity from another and returns the difference. |
| POST | `/divide` | Divides two compatible quantities and returns their numerical ratio. |

### Measurement History APIs

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/history/operation/{operation}` | Retrieves historical measurements filtered by operation, such as ADD or COMPARE. |
| GET | `/history/type/{type}` | Retrieves stored operations belonging to a measurement category such as LENGTH or WEIGHT. |
| GET | `/history/errored` | Retrieves measurement operations that encountered errors. |
| GET | `/count/{operation}` | Returns the number of stored operations for a specified operation type. |

### API Request and Response Handling

- POST endpoints accept measurement values, units, and measurement types in JSON format.
- Arithmetic endpoints support an optional target unit where applicable.
- Successful operations return calculated results and relevant measurement information.
- Invalid inputs or unsupported operations return structured error responses.
- History endpoints return stored measurement records.
- Operation count endpoints return the number of matching records.

### Example API Calls

**Compare quantities:**

```text
POST /api/v1/quantities/compare
```

Example operation: 1 foot compared with 12 inches.

**Convert quantity:**

```text
POST /api/v1/quantities/convert
```

Example operation: Convert 2 feet into 24 inches.

**Retrieve addition history:**

```text
GET /api/v1/quantities/history/operation/ADD
```

**Retrieve operation count:**

```text
GET /api/v1/quantities/count/COMPARE
```

### HTTP Status Codes

| Status Code | Meaning |
|---|---|
| 200 OK | Request processed successfully |
| 400 Bad Request | Invalid input or unsupported measurement operation |
| 404 Not Found | Requested API endpoint does not exist |
| 500 Internal Server Error | Unexpected application error |

---

## 9. Validation and Exception Handling

The application implements request validation using Jakarta Bean Validation and centralized REST exception handling.

### Validations

- Required measurement values must be provided.
- Unit names and measurement types cannot be blank.
- Measurement units must belong to supported categories.
- Arithmetic requires compatible measurement types.
- Unsupported temperature arithmetic is rejected.
- Division by zero is prevented.

### Global Exception Handler

UC17 uses `@RestControllerAdvice` and `@ExceptionHandler` to handle API errors centrally.

This provides consistent error responses containing:

- Timestamp
- HTTP status code
- Error category
- Error message
- Request path

---

## 10. Project Structure

```text
quantity-measurement-app/
│
├── src/
│   ├── main/
│   │   ├── java/com/bridgelabz/quantitymeasurement/
│   │   │   │
│   │   │   ├── QuantityMeasurementApplication.java
│   │   │   ├── QuantityMeasurementApp.java
│   │   │   ├── Quantity.java
│   │   │   ├── IMeasurable.java
│   │   │   ├── LengthUnit.java
│   │   │   ├── WeightUnit.java
│   │   │   ├── VolumeUnit.java
│   │   │   ├── TemperatureUnit.java
│   │   │   │
│   │   │   ├── controller/
│   │   │   ├── service/
│   │   │   ├── repository/
│   │   │   ├── entity/
│   │   │   ├── model/
│   │   │   ├── dto/
│   │   │   ├── exception/
│   │   │   └── util/
│   │   │
│   │   └── resources/
│   │       ├── application.properties
│   │       └── db/schema.sql
│   │
│   └── test/
│       └── java/com/bridgelabz/quantitymeasurement/
│           ├── controller/
│           ├── repository/
│           ├── integration/
│           └── Unit and Integration Tests
│
├── .mvn/
├── mvnw
├── mvnw.cmd
├── pom.xml
├── .gitignore
└── README.md
```

---

## 11. Use Case Progression

The application was implemented through 17 progressive use cases.

| Use Case | Implementation |
|---|---|
| UC1–UC4 | Basic quantity equality and length comparisons |
| UC5–UC6 | Unit conversion and arithmetic operations |
| UC7–UC10 | Generic programming, measurement abstractions, and reusable operations |
| UC11 | Volume measurement support |
| UC12 | Subtraction and division |
| UC13 | Functional programming and arithmetic refactoring |
| UC14 | Temperature measurement and arithmetic restrictions |
| UC15 | N-Tier architecture with DTOs, services, repositories, and caching |
| UC16 | JDBC integration, H2 persistence, SQL transactions, and connection pooling |
| UC17 | Spring Boot REST API, Spring Data JPA, validation, Swagger, and integration testing |

### Development Evolution

**Phase 1 — Core Java**

Implemented quantity comparison, conversion, and arithmetic using Java classes and object-oriented programming.

**Phase 2 — Reusable Architecture**

Introduced generics, common interfaces, additional measurement categories, functional programming, and temperature-specific restrictions.

**Phase 3 — N-Tier Architecture**

Separated the application into controller, service, repository, entity, model, and DTO layers.

**Phase 4 — Database Integration**

Introduced JDBC, H2 database persistence, connection pooling, transaction management, and operation history.

**Phase 5 — Spring Boot Application**

Developed REST endpoints with Spring Boot and integrated Spring Data JPA, request validation, API documentation, and automated testing.

---

## 12. How to Run the Application

### Prerequisites

- Java JDK 17 or higher
- Git
- IntelliJ IDEA or another Java IDE
- Postman or curl for API testing

The project includes Maven Wrapper files, so installing Maven separately is optional.

### Clone the Repository

```bash
git clone <repository-url>
cd quantity-measurement-app
git switch develop
```

The implementation is maintained on the `develop` branch.

### Compile the Project

```bash
./mvnw clean compile
```

### Run All Tests

```bash
./mvnw clean test
```

### Start Spring Boot

```bash
./mvnw spring-boot:run
```

The application runs at:

```text
http://localhost:8080
```

### Package and Run the JAR

```bash
./mvnw clean package
```

```bash
java -jar target/quantity-measurement-app-0.0.1-SNAPSHOT.jar
```

---

## 13. Swagger / OpenAPI Documentation

Swagger provides interactive documentation for the REST APIs.

**Swagger UI:**

http://localhost:8080/swagger-ui.html

**OpenAPI Specification:**

http://localhost:8080/v3/api-docs

Developers can explore available endpoints, inspect request parameters, and execute API calls directly from Swagger UI.

---

## 14. H2 Database Console

The application provides an H2 database console for development and testing.

**Console URL:**

http://localhost:8080/h2-console

**Database Configuration:**

```text
JDBC URL: jdbc:h2:mem:quantitymeasurementdb
Username: sa
Password: (blank)
```

The UC17 development database is in-memory, so stored records are cleared when the application stops.

---

## 15. Application Monitoring

Spring Boot Actuator provides monitoring capabilities.

| Endpoint | Purpose |
|---|---|
| `/actuator/health` | Application health status |
| `/actuator/info` | Application information |
| `/actuator/metrics` | Application metrics |

**Example:**

```text
http://localhost:8080/actuator/health
```

---

## 16. Automated Testing

The application uses automated testing throughout development.

### Testing Frameworks

- JUnit 5 for unit testing.
- Mockito for mocking dependencies.
- MockMvc for testing REST endpoints.
- Spring Boot Test for integration testing.
- H2 for database testing.

### Test Coverage

The test suite verifies:

- Quantity comparison and conversion.
- Arithmetic operations.
- Measurement compatibility.
- Invalid input handling.
- Temperature arithmetic restrictions.
- Controller and service interactions.
- Database persistence and retrieval.
- REST endpoint functionality.
- HTTP status codes.
- Spring Boot application integration.

### Run All Tests

```bash
./mvnw clean test
```

### Run REST Controller Tests

```bash
./mvnw -Dtest=QuantityRestControllerTest test
```

### Run Integration Tests

```bash
./mvnw -Dtest=QuantityMeasurementApplicationTests test
```

### Generate Test Reports

```bash
./mvnw surefire-report:report
```

Report location:

```text
target/site/surefire-report.html
```

---

## 17. Git Branching Strategy

The project follows a structured feature-branch development workflow.

### Branch Structure

```text
main
 └── README.md

develop
 ├── UC1–UC14 Core Java Implementations
 ├── UC15 N-Tier Architecture
 ├── UC16 JDBC Integration
 └── UC17 Spring Boot REST API and JPA
```

| Branch | Purpose |
|---|---|
| `main` | README and project documentation |
| `develop` | Integrated source code |
| `feature/UCx/name` | Individual use-case implementations |

### Development Workflow

1. Create a feature branch from `develop`.
2. Implement the use case.
3. Write and execute tests.
4. Commit the changes.
5. Push the feature branch.
6. Merge into `develop`.

The `main` branch is maintained separately for project documentation.

---

## 18. Concepts Demonstrated

The project demonstrates practical knowledge of:

- Object-Oriented Programming
- Java Generics and Interfaces
- Enums and Functional Interfaces
- Lambda Expressions
- Custom Exception Handling
- SOLID Principles
- Layered Architecture
- Repository and DTO Patterns
- Dependency Injection
- JDBC and Connection Pooling
- SQL and Transaction Management
- Spring Boot Auto-Configuration
- RESTful Web Services
- Spring Data JPA and Hibernate
- Jakarta Bean Validation
- Global Exception Handling
- JUnit and Mockito Testing
- Git Feature Branching

---

## 19. Future Enhancements

Possible future enhancements include:

- React-based frontend.
- Spring Security and JWT authentication.
- MySQL or PostgreSQL integration.
- Docker containerization.
- CI/CD pipelines.
- Pagination and sorting for measurement history.
- Additional measurement categories such as speed, area, time, and pressure.
- Analytics and reporting dashboards.
- Cloud deployment.

---

## 20. Conclusion

The **Quantity Measurement Application** demonstrates the complete development journey from a basic Java measurement program to an enterprise-style Spring Boot backend.

Through 17 use cases, the project introduces object-oriented programming, generics, reusable arithmetic logic, exception handling, layered architecture, JDBC persistence, Spring Data JPA, REST APIs, and automated testing.

The final application provides a reusable measurement engine, accessible through RESTful services, with structured request handling, database-backed operation history, centralized error handling, and interactive API documentation.

---

## Author

**Abhinav**

Developed as part of the **BridgeLabz Java Development Training Program**.

**Project:** Quantity Measurement Application  
**Total Use Cases:** 17  
**Programming Language:** Java 17  
**Backend Framework:** Spring Boot  
**Database:** H2 / Spring Data JPA  
**Build Tool:** Maven  
**Version Control:** Git & GitHub
