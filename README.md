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