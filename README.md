# microservices

Hands-on Spring Cloud microservices practice.

| Service | Port | Role |
|---|---|---|
| eureka-server | 8761 | Service registry |
| config-server | 8888 | Central configuration (reads `config-repo/`) |
| api-gateway | 8080 | Single entry point, routes by path |
| customer-service | 8081 | Customers + PostgreSQL |
| procuration-service | 8082 | Procurations, calls customer-service via OpenFeign + Resilience4j |

Stack: Java 21, Spring Boot 4.0.10, Spring Cloud 2025.1.5, PostgreSQL, Docker Compose.

Study guide: `docs/Microservices-Study-Guide.pdf`
