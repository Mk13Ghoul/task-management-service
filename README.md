Task Management Service – Spring Boot
Overview

The Task Management Service is a RESTful backend application built using Java and Spring Boot that allows users to create, manage, and track tasks. The system provides endpoints to create, retrieve, update, and delete tasks while maintaining a clean and scalable backend architecture.

In addition to basic CRUD functionality, the application integrates with an external mock API to simulate synchronization of task completion status with another service. Whenever a task is marked as COMPLETED, the system automatically triggers a call to an external API endpoint to notify that system about the updated task status.

The project is designed to follow production-grade backend architecture principles, including layered architecture, validation, exception handling, logging, retry logic for external API calls, and unit testing.

This project demonstrates practical backend engineering skills including REST API design, service abstraction, database persistence, external API integration, and automated testing.

Key Features
Task Management

The application allows users to perform full lifecycle management of tasks:

• Create a new task
• Retrieve all tasks
• Retrieve a specific task by ID
• Update task details and status
• Delete tasks

Each task maintains metadata such as priority level, timestamps, and status.

External API Synchronization

A key feature of this project is integration with an external mock API.

Whenever a task's status changes to COMPLETED, the service automatically sends a request to an external endpoint to synchronize the task status.

This simulates a real-world scenario where multiple services communicate with each other.

The integration includes:

• HTTP communication using Spring REST client
• Logging of external API calls
• Retry mechanism to handle temporary failures

Retry Logic for Reliability

External services may fail or become temporarily unavailable. To improve reliability, the application implements retry logic.

If the external API call fails, the system automatically retries the request a limited number of times before logging the failure. This helps simulate production-level resiliency when interacting with other services.

Validation and Error Handling

The application includes strong input validation and centralized error handling.

Request payloads are validated using standard validation annotations to ensure required fields are present and correctly formatted.

If invalid data is provided, the system returns clear and meaningful error responses.

Global exception handling ensures that errors are returned in a consistent structure across the application.

Automated Testing

The project includes automated unit tests to ensure reliability and maintainability.

Testing covers both:

Service Layer Testing

Business logic validation

External API call verification

Repository interaction mocking

Controller Layer Testing

REST endpoint validation

HTTP request and response testing

API contract verification

Testing is implemented using:

JUnit 5

Mockito

MockMvc

These tests help ensure that the application behaves correctly under both normal and exceptional conditions.

Technology Stack

The project is implemented using the following technologies:

Programming Language

Java 17

Framework

Spring Boot

Web Layer

Spring Web (REST APIs)

Persistence Layer

Spring Data JPA

Hibernate

Database

H2 in-memory database

Build Tool

Maven

Testing Frameworks

JUnit 5

Mockito

Spring Boot Test

MockMvc

Logging

SLF4J

System Architecture

The project follows a layered architecture to maintain separation of concerns and improve maintainability.

Controller Layer

Handles incoming HTTP requests and returns responses to the client.

Responsibilities include:

Mapping REST endpoints

Request validation

Delegating operations to the service layer

Service Layer

Contains the business logic of the application.

Responsibilities include:

Managing task lifecycle operations

Triggering external API synchronization

Applying business rules

Repository Layer

Handles database interaction using Spring Data JPA.

Responsibilities include:

CRUD operations

Entity persistence

Database abstraction

Entity Layer

Defines the core data model used by the application.

The main entity in this project is Task, which represents a unit of work with attributes such as title, description, priority, and status.

Exception Handling Layer

Provides centralized error handling using global exception interceptors.

This ensures consistent error responses and cleaner controller code.

Task Entity Model

Each task contains the following fields:

Field	Description
id	Unique identifier for the task
title	Title of the task (required)
description	Additional task details
status	Current task status (PENDING, IN_PROGRESS, COMPLETED)
priority	Priority level (LOW, MEDIUM, HIGH)
createdAt	Timestamp when task was created
updatedAt	Timestamp when task was last modified
API Endpoints

The service exposes REST endpoints for task management.

Method	Endpoint	Description
POST	/api/tasks	Create a new task
GET	/api/tasks	Retrieve all tasks
GET	/api/tasks/{id}	Retrieve task by ID
PUT	/api/tasks/{id}	Update an existing task
DELETE	/api/tasks/{id}	Delete a task
External API Integration

When a task status becomes COMPLETED, the application sends a request to an external endpoint.

Example payload sent:

{
  "taskId": "123",
  "status": "COMPLETED"
}

This simulates communication between microservices in a distributed system.

Project Structure

The project follows a clean and organized directory structure:

src/main/java
 ├── controller
 ├── service
 ├── repository
 ├── entity
 ├── dto
 ├── exception
 └── config

src/test/java
 ├── controller
 ├── service
 └── integration

This structure helps maintain separation between application layers and improves scalability.

How to Run the Project

To run the project locally:

Clone the repository

Build the project using Maven

Start the Spring Boot application

Once the application starts, the API server will run on:

http://localhost:8080

You can interact with the API using tools such as Postman or curl.

The application uses an H2 in-memory database, which means no external database setup is required.

Running Tests

The project includes unit tests for service and controller layers.

Running the test suite validates:

Business logic correctness

API endpoint behavior

External service interactions

All tests can be executed using the project’s build tool.

Design Principles Followed

The implementation follows several important software engineering principles:

Separation of concerns

Layered architecture

Single responsibility principle

Clean and readable code

Testable service design

These practices help make the system easier to maintain, extend, and test.

Future Improvements

Potential improvements for this project include:

• Adding Swagger/OpenAPI documentation
• Implementing Docker containerization
• Adding authentication and authorization
• Using PostgreSQL instead of H2 for persistence
• Implementing integration tests using Testcontainers

Author

Mayank Kumar
