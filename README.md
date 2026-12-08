# Fitness Tracker Backend — Microservices

A fitness tracking backend being evolved from a Spring Boot monolithic application into a microservices-based architecture.

## Architecture

The project currently contains four independent Spring Boot services:

| Service | Responsibility |
|---|---|
| `user_service` | User management and user-related operations |
| `activity_service` | Fitness activity management and user validation |
| `ai_service` | Fitness recommendations |
| `eureka` | Service discovery and registration |

### Service Communication

Services use service discovery through Eureka. Inter-service communication is implemented using Spring WebClient.

## Technology Stack

- Java
- Spring Boot
- Spring WebFlux WebClient
- Spring Cloud Netflix Eureka
- MongoDB
- Maven

## Repository Structure

```text
fitness-microservices/
├── activity_service/
├── ai_service/
├── eureka/
├── user_service/
├── .gitignore
├── .gitattributes
└── README.md

```

## Development Approach

The project is being developed incrementally, with a focus on:

- Independent service boundaries
- Service discovery
- Inter-service communication
- Database ownership
- Error handling
- Scalability and maintainability
- Testing and production readiness

## Author

Ritesh Thapliyal  
Backend Developer | Java | Spring Boot
