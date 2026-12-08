# Airline Booking Backend

A Java Spring Boot backend project for learning and building real-world backend systems through an airline booking domain.

The project starts as a modular monolith and will gradually evolve to explore transactions, concurrency control, caching, asynchronous workflows, distributed-system design, and production concerns.

## Current Features

### Scheduled Flights

- Create a scheduled flight
- Get a scheduled flight by ID
- Search flights by origin, destination, and departure date
- Validate incoming API requests
- Persist flight data in MySQL
- Manage database schema changes with Flyway

Current API endpoints:

```text
POST /api/flights

GET /api/flights/{id}

GET /api/flights?origin=YYZ&destination=YVR&date=2026-12-09
```

Flight search returns an empty array when no matching flights are found.

## Planned Scope

The project will gradually expand to include:

- Flight and seat availability
- Seat reservation and temporary holds
- Booking lifecycle management
- Simulated payment flow
- Cancellation and seat release
- Transaction boundaries
- Concurrency control and locking
- Prevention of seat overselling
- Database indexing and performance tuning
- Redis caching
- Messaging and asynchronous workflows
- Authentication and authorization
- Docker
- Observability
- Load testing
- Multi-instance and distributed-system evolution

Advanced infrastructure will be introduced when a real application requirement motivates it rather than being added only for demonstration.

## Tech Stack

- Java 25
- Spring Boot 4.2
- Maven
- Spring Web / Spring MVC
- Spring Data JPA
- Hibernate
- MySQL 9.7 LTS
- Flyway
- Jakarta Validation
- Springdoc OpenAPI / Swagger UI
- Spring Boot DevTools

## Project Structure

The project currently follows a domain-oriented structure.

```text
src/main/java/com/aiter/airlinebooking/
├── flight/
│   ├── dto/
│   ├── ScheduledFlight.java
│   ├── ScheduledFlightController.java
│   ├── ScheduledFlightRepository.java
│   └── ScheduledFlightService.java
└── ...
```

Additional domains such as booking, payment, users, and seat inventory will be introduced as the system evolves.

## Database

The application uses MySQL.

Database schema changes are managed through versioned Flyway migrations:

```text
src/main/resources/db/migration/
```

Hibernate validates the schema rather than creating or updating it automatically.

## Environment Configuration

Create a local `.env` file based on `.env.example`.

```env
DB_PASSWORD=your_database_password
```

The real `.env` file is excluded from Git and should never contain credentials committed to the repository.

## Running the Application

Start the backend with the Maven wrapper:

```bash
./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

The application runs locally on:

```text
http://localhost:8080
```

## API Documentation

Swagger UI is available while the application is running:

```text
http://localhost:8080/swagger-ui/index.html
```

OpenAPI specification:

```text
http://localhost:8080/v3/api-docs
```

## Development Direction

This project is designed as a backend systems learning project rather than a collection of isolated CRUD endpoints.
Current development status: scheduled flight creation, retrieval, and route/date search are complete. The next domain milestone is seat inventory and reservation.
The system will evolve from basic request handling and persistence toward problems such as:

```text
flight search
→ seat inventory
→ booking
→ temporary seat hold
→ payment
→ confirmation / cancellation
→ concurrency and consistency
→ caching and asynchronous processing
→ distributed-system evolution
```

The goal is to understand why backend mechanisms become necessary, how they work, and how the same architectural ideas can transfer beyond the Java/Spring ecosystem.