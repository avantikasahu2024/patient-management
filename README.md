# Patient Management System

## 1. Project Overview

Patient Management System is a RESTful web application developed using Java and Spring Boot.
It provides APIs to manage patient records with PostgreSQL database integration.

This project demonstrates the implementation of CRUD operations and REST API development using Spring Boot.

## 2. Technologies Used

| Technology | Version / Tool |
|---|---|
| Java | 21 |
| Spring Boot 4.0.10 | Project configured version |
| Spring Data JPA | Included |
| Hibernate | Included |
| PostgreSQL | Database |
| Maven | 3.9.16 |
| Spring Tool Suite | 4.32.2 |
| Postman | API Testing |
| pgAdmin | Database Management |

## 3. Development Environment

- Operating System: Windows
- IDE: Spring Tool Suite (STS)
- JDK: Java 21
- Build Tool: Maven
- Database: PostgreSQL

## 4. Project Structure

```text
patient-management
├── src
│   ├── main
│   │   ├── java
│   │   │   └── com.docedge.patientmanagement
│   │   │       ├── controller
│   │   │       ├── entity
│   │   │       ├── repository
│   │   │       ├── service
│   │   │       └── PatientManagementApplication.java
│   │   └── resources
│   │       └── application.properties
│   └── test
├── pom.xml
├── mvnw
└── mvnw.cmd
```

## 5. Implemented Features

- Create Patient Record (POST)
- Retrieve All Patient Records (GET)
- Retrieve Patient by ID (GET)
- Update Patient Record (PUT)
- Partially Update Patient Record (PATCH)
- Delete Patient Record (DELETE)
- PostgreSQL Database Integration

## 6. Database Configuration

The application uses PostgreSQL as its database.

Database connection properties are configured in `application.properties`.

Before running the application, configure your local PostgreSQL database credentials.

## 7. How to Run the Project

1. Clone the GitHub repository.
2. Import the project into Spring Tool Suite as an Existing Maven Project.
3. Ensure Java 21 and Maven are configured.
4. Create a PostgreSQL database.
5. Configure database connection details in `application.properties`.
6. Update Maven dependencies.
7. Run `PatientManagementApplication.java` as a Spring Boot Application.

## 8. API Testing

All implemented CRUD APIs, including PATCH, have been tested successfully using Postman.

## 9. Repository

GitHub: https://github.com/avantikasahu2024/patient-management
