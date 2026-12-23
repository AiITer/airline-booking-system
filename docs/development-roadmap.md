# Development Roadmap

## Phase 1 — Core Backend

- Spring Boot project structure
- Scheduled flight creation and retrieval
- Flight search by origin, destination, and departure date
- MySQL persistence
- Flyway database migrations
- Request validation
- API documentation with Swagger
- Seat inventory
- Seat availability
- Booking creation
- Temporary seat hold
- Simulated payment
- Booking confirmation
- Cancellation and seat release

## Phase 2 — Correctness and Concurrency

- Define transaction boundaries for booking and payment workflows
- Prevent seat overselling under concurrent requests
- Ensure only one booking can successfully claim the last available seat
- Explore optimistic and pessimistic locking
- Handle concurrent seat reservation safely
- Transaction isolation
- Idempotent booking and payment operations
- Enforce valid booking state transitions and reject invalid transitions
- Seat hold expiration and recovery
- Payment failure and seat release
- Database indexing and query performance

## Phase 3 — Performance and Asynchronous Processing

- Redis caching where repeated reads justify it
- Cache flight search and availability data where appropriate
- Introduce background processing for non-blocking work
- Message queue integration
- Retry and failure handling
- Asynchronous booking or payment-related workflows where justified
- Publish booking events after successful booking confirmation
- Connection pool and database performance analysis
- Load testing and bottleneck identification

## Phase 4 — Distributed-System Evolution

- Run multiple backend instances
- Identify which state must remain shared
- Keep seat inventory and booking state consistent across multiple application instances
- Split services only where real system pressure justifies it
- Service-to-service communication
- Distributed consistency
- Saga and compensation workflows
- Failure recovery across service boundaries
- Evaluate messaging patterns for cross-service coordination

## Phase 5 — Production Engineering

- Authentication and authorization
- Docker
- Automated unit and integration tests
- Structured logging
- Metrics and monitoring
- Prometheus and Grafana
- Health checks
- Configuration management
- CI/CD
- Lightweight cloud deployment
- Production-oriented failure handling and observability

## Development Principle

Advanced infrastructure will be introduced only when a real application requirement motivates it.

The project is intended to evolve from a modular monolith into a more complex backend system while preserving clear domain boundaries and reliable business behavior.

The primary goal is not to accumulate technologies, but to understand why mechanisms such as transactions, locking, caching, messaging, and distributed coordination become necessary and how they solve concrete backend problems.