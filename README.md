# E-Commerce Microservices

A Spring Boot based e-commerce application using a microservices architecture.

## Architecture

The application consists of:

- API Gateway
- Eureka Service Discovery
- User Service
- Product Service
- Inventory Service

## Technologies

- Java
- Spring Boot
- Spring Cloud
- Spring Data JPA
- MySQL
- Eureka
- Spring Cloud Gateway
- Maven
- Docker
- AWS

## Services

| Service | Port | Description |
|---------|------|-------------|
| API Gateway | 8084 | Entry point |
| Eureka Server | 8761 | Service discovery |
| User Service | 8055 | User management |
| Product Service | 8082 | Product management |
| Inventory Service | 8083 | Inventory management |

## Running the Application

Start services in the following order:

1. Eureka Server
2. User Service
3. Product Service
4. Inventory Service
5. API Gateway



## Advanced Backend Development (We are going to cover below all topic)
Phase 1: Performance Fundamentals
1. Database Optimization
2. Redis Caching

Phase 2: Messaging and Data Consistency
3. Advanced Kafka — partitions, consumer groups, retries, DLQ, idempotency.
4. Distributed Transactions — Saga, orchestration, choreography, compensation.
5. Inventory Reservation — stock reservation, expiration, concurrency, overselling prevention.
6. Outbox Pattern — reliable database-to-Kafka event publishing, CDC, Debezium.

Phase 3: Reliability and Scalability
7. Resilience4j
- Circuit breaker, retry, timeout, rate limiter, bulkhead
- Fallback strategies and failure handling
8. Backend Scaling
- Load balancing, horizontal scaling, stateless services
- Kubernetes, autoscaling, caching and bottlenecks

Phase 4: Search and Observability
9.  Elasticsearch — indexing, mappings, full-text search, analyzers.
10. Centralized Logging — structured logs, correlation IDs, Elasticsearch and Kibana.
11. Distributed Tracing and Prometheus
- OpenTelemetry, Jaeger or Zipkin, trace IDs
- Metrics, alerting and Grafana dashboards

Phase 5: Advanced Architecture
12. CQRS Pattern — separate command and query models, read/write optimization.
13. Event Sourcing — event store, replay, projections, snapshots, versioning.

Phase 7: Advanced Security
14. Spring Security, OAuth 2.0, OpenID Connect, JWT ,RBAC, service-to-service security, secrets, encryption