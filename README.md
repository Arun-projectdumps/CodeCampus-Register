# CodeCampus Register

CodeCampus Register is a Spring Boot student registration app with a polished frontend that demonstrates the API working in real time.

## Features

- Register students through a responsive web UI
- View live JSON request and response payloads
- List all registered students from the API
- Track DSA-focused insights including favorite topics, problems solved, leaderboard rankings, and topic distribution

## Tech Stack

- Java 17
- Spring Boot
- Maven
- HTML, CSS, JavaScript

## API Endpoints

- `POST /api/students`
- `GET /api/students`
- `GET /api/students/dsa-dashboard`
- `POST /registerStudents` legacy alias

## Run Locally

```bash
mvn spring-boot:run
```

Open `http://localhost:8081/`.

