# Howard University Event Registration System

**Author:** Edward Kofi Sie  
**Course:** CSCI 363 – Large Scale Programming  
**Semester:** Fall 2026  
**Capstone:** Option 2

## Project Overview

This project implements an event registration system for Howard University using Java and object-oriented programming principles. The system allows authorized users to create events, manage attendees, process registrations, and enforce event capacity restrictions.

## Features

- Event creation, retrieval, modification, closure, and cancellation.
- Attendee creation and retrieval.
- Event registration and registration cancellation.
- Role-based authorization for event creation.
- Prevention of duplicate identifiers and registrations.
- Enforcement of maximum event capacity.
- Retrieval of registered attendees and their events.
- Custom exception handling.

## Technologies Used

- Java 21
- JUnit 5
- Java Collections Framework
- Git and GitHub

## Project Design

The system consists of the following main classes:

| Class | Responsibility |
|---|---|
| Event | Stores event information and status. |
| Attendee | Stores attendee information. |
| Registration | Represents the relationship between an attendee and an event. |
| EventRegistrationService | Implements the system's business logic. |
| EventStatus | Defines available event statuses. |
| RegistrationStatus | Defines available registration statuses. |
| UserRole | Defines authorization roles. |

Custom exceptions are used to handle invalid operations and business rule violations.

## Compilation and Testing

The project requires Java 21 and JUnit Platform Console Standalone 1.11.4.

From the repository root, install the testing dependency:

```bash
mkdir -p lib build/project build/test

curl -fL https://repo.maven.apache.org/maven2/org/junit/platform/junit-platform-console-standalone/1.11.4/junit-platform-console-standalone-1.11.4.jar -o lib/junit-platform-console-standalone-1.11.4.jar
```

Compile the application:

```bash
javac -d build/project $(find src/org/howard/edu/lsp/project -name "*.java")
```

Compile the tests:

```bash
javac -cp "build/project:lib/junit-platform-console-standalone-1.11.4.jar" -d build/test $(find test/org/howard/edu/lsp/project -name "*.java")
```

Run the tests:

```bash
java -jar lib/junit-platform-console-standalone-1.11.4.jar execute --class-path "build/project:build/test" --scan-class-path
```

## Test Results

| Test Class | Passed |
|---|---:|
| EventManagementTest | 21 |
| AttendeeManagementTest | 10 |
| RegistrationManagementTest | 28 |
| Total | 59 |

All 59 tests passed successfully.

## Design Assumptions and Limitations

- The application uses in-memory storage through Java HashMaps.
- Data is not retained after the application terminates.
- Authorization assumes that the caller supplies a trusted user role.
- An attendee cannot register for the same event again after canceling a previous registration.
- Zero-capacity events are permitted but cannot accept registrations.
- Canceling an event prevents new registrations but preserves existing registration records.
- Repeated registration cancellation does not release additional capacity.
- The current implementation is intended for single-threaded execution.

These are implementation decisions and are subject to clarification of the project requirements.

## Cloud Architecture

The proposed cloud architecture uses AWS Lambda, Amazon API Gateway, Amazon DynamoDB, Amazon Cognito, AWS IAM, and Amazon CloudWatch.

Further details are provided in CloudArchitecture.pdf. The cloud architecture is a proposed deployment design and has not been deployed.

## Repository

https://github.com/Eddie-Sie/LSP_REPO_Sampa
