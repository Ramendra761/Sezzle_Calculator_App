# Sezzle Calculator

## Overview

Sezzle Calculator is a full-stack calculator application built using **Spring Boot** for the backend and **React with TypeScript** for the frontend.

The application provides a clean and responsive user interface that allows users to perform common mathematical operations while delegating all business logic to a RESTful Spring Boot API.

The project was developed with an emphasis on:

* Clean architecture
* Readable and maintainable code
* Input validation
* Exception handling
* Unit testing
* Docker support
* Cross-platform execution

---

# Features

## Supported Operations

* Addition
* Subtraction
* Multiplication
* Division
* Power (xʸ)
* Percentage
* Square Root

## Validation

The application validates user input on both the frontend and backend.

Examples include:

* First number is mandatory.
* Second number is mandatory for all operations except Square Root.
* Division by zero is not allowed.
* Square root of a negative number is not allowed.
* Invalid operations are rejected.
* Invalid request payloads return meaningful error messages.

### Error Handling

A centralized Global Exception Handler is implemented in the backend to provide consistent and meaningful error responses.

Frontend validation messages are displayed to the user without exposing internal server errors.

---

# Technology Stack

## Backend

* Java 17
* Spring Boot
* Maven
* JUnit 5
* Mockito
* Docker

## Frontend

* React
* TypeScript
* Axios
* Jest
* React Testing Library
* CSS
* Docker
* Nginx

---

# Project Structure

```text
SezzleCalculator
│
├── backend
│   ├── src
│   │   ├── main
│   │   └── test
│   ├── .mvn
│   ├── mvnw
│   ├── mvnw.cmd
│   ├── Dockerfile
│   └── pom.xml
│
├── frontend
│   ├── public
│   ├── src
│   │   ├── components
│   │   ├── config
│   │   ├── services
│   │   ├── types
│   │   └── tests
│   ├── Dockerfile
│   ├── package.json
│   └── package-lock.json
│
├── docker-compose.yml
├── README.md
└── .gitignore
```

---

# Backend Architecture

The backend follows a simple layered architecture.

```text
Client
   │
   ▼
Controller
   │
   ▼
Validator
   │
   ▼
Service
   │
   ▼
Response
```

### Controller

Receives HTTP requests and returns HTTP responses.

### Validator

Performs request validation before business logic is executed.

### Service

Contains all calculator business logic.

### Global Exception Handler

Returns consistent error responses for invalid requests and runtime exceptions.

---

# Frontend Architecture

The frontend is intentionally lightweight.

```text
App
 │
 ▼
Calculator Component
 │
 ├── User Input
 ├── Operation Selection
 ├── Validation
 ├── API Call
 └── Result Display
```

The application uses:

* Functional Components
* React Hooks (`useState`)
* Axios for REST communication
* CSS for styling

---

# REST API

## Endpoint

```
POST /api/calculator
```

---

## Sample Request - Addition

```json
{
  "number1": 10,
  "number2": 20,
  "operation": "ADD"
}
```

### Response

```json
{
  "result": 30
}
```

---

## Sample Request - Division

```json
{
  "number1": 100,
  "number2": 4,
  "operation": "DIVIDE"
}
```

### Response

```json
{
  "result": 25
}
```

---

## Sample Request - Square Root

```json
{
  "number1": 25,
  "operation": "SQRT"
}
```

### Response

```json
{
  "result": 5
}
```

---

## Sample Error Response

### Request

```json
{
  "number1": 10,
  "number2": 0,
  "operation": "DIVIDE"
}
```

### Response

```json
{
  "message": "Division by zero is not allowed."
}
```

---

# Supported Operations

| Operation      | Value      |
| -------------- | ---------- |
| Addition       | ADD        |
| Subtraction    | SUBTRACT   |
| Multiplication | MULTIPLY   |
| Division       | DIVIDE     |
| Power          | POWER      |
| Percentage     | PERCENTAGE |
| Square Root    | SQRT       |

---

# Running the Application

The project can be executed in three different ways:

* Run locally
* Run individual Docker containers
* Run the complete application using Docker Compose

---

# Running Locally

## Backend

Navigate to the backend directory.

### Windows PowerShell

```powershell
cd (backend) SezzleCalculator\SezzleCalculator
.\mvnw.cmd spring-boot:run
```

### Windows Command Prompt

```cmd
cd (backend) SezzleCalculator\SezzleCalculator
mvnw.cmd spring-boot:run
```

### Linux / macOS

```bash
cd (backend) SezzleCalculator\SezzleCalculator
./mvnw spring-boot:run
```

Backend URL

```
http://localhost:8080
```

---

## Frontend

Navigate to the frontend directory.

```bash
cd (frontend)SezzleCalculatorFrontend\sezzle-calculator-frontend
```

Install dependencies.

```bash
npm install
```

Start the application.

```bash
npm start
```

Frontend URL

```
http://localhost:3000
```

---

# Running Unit Tests

## Backend

### Windows PowerShell

```powershell
cd (backend) SezzleCalculator\SezzleCalculator
.\mvnw.cmd test
```

### Windows Command Prompt

```cmd
cd (backend) SezzleCalculator\SezzleCalculator
mvnw.cmd test
```

### Linux / macOS

```bash
cd (backend) SezzleCalculator\SezzleCalculator
./mvnw test
```

---

## Frontend

```bash
cd (frontend)SezzleCalculatorFrontend\sezzle-calculator-frontend
npm test
```

---

# Running with Docker

Each application contains its own Dockerfile.

---

## Backend

Navigate to the (backend) SezzleCalculator\SezzleCalculator folder.

Build the Docker image.

```bash
docker build -t sezzle-backend .
```

Run the container.

```bash
docker run -d -p 8080:8080 --name sezzle-backend sezzle-backend
```

View logs.

```bash
docker logs sezzle-backend
```

Stop the container.

```bash
docker stop sezzle-backend
```

---

## Frontend

Navigate to the (frontend)SezzleCalculatorFrontend\sezzle-calculator-frontend folder.

Build the Docker image.

```bash
docker build -t sezzle-frontend .
```

Run the container.

```bash
docker run -d -p 3000:80 --name sezzle-frontend sezzle-frontend
```

View logs.

```bash
docker logs sezzle-frontend
```

Stop the container.

```bash
docker stop sezzle-frontend
```

---

# Running with Docker Compose

From the project root directory execute:

```bash
docker compose up
```

Docker Compose automatically:

* Builds the backend image.
* Builds the frontend image.
* Creates both containers.
* Creates the required Docker network.
* Starts both applications.

Frontend

```
http://localhost:3000
```

Backend

```
http://localhost:8080
```

Stop all containers.

```bash
docker compose down
```

If Dockerfiles or source code change, rebuild the images.

```bash
docker compose up --build
```

View logs.

```bash
docker compose logs
```

Follow logs.

```bash
docker compose logs -f
```

---

# Design Decisions

* Spring Boot is used for implementing the REST API and calculator business logic.
* React with TypeScript provides a clean and type-safe user interface.
* Business logic is isolated inside the service layer.
* Validation is performed on both frontend and backend to improve user experience and ensure data integrity.
* Global exception handling provides consistent API responses.
* Axios simplifies communication between the frontend and backend.
* Docker enables consistent execution across different environments.
* Docker Compose allows the complete application to be started using a single command.
* No database is used because the application performs stateless mathematical calculations.

---

# Assumptions

* The application performs one calculation per request.
* Users provide numeric input through the user interface.
* Calculation history is not persisted.
* Authentication and authorization are outside the scope of this assignment.
* The project is intended to demonstrate a clean full-stack implementation rather than production-scale infrastructure.

---

# Future Improvements

* Calculation history
* Scientific calculator functions
* Authentication and authorization
* Light/Dark theme support
* CI/CD pipeline
* Kubernetes deployment
* Monitoring and logging
* Calculation audit history

---

# Notes

* The backend uses the Maven Wrapper (`mvnw` / `mvnw.cmd`), so a separate Maven installation is not required.
* Windows PowerShell requires `.\` before `mvnw.cmd` because PowerShell does not execute commands from the current directory by default.
* Docker Compose builds the required Docker images automatically if they are not already available.

---

# Author

**Ramendra Bahadur Srivastava**

Thank you for reviewing this project.
