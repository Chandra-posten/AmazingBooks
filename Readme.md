### Non-Functional Requirements Addressed
- **Scalability**: Independent scaling of microservices
- **Security**: OAuth2 authentication and authorization
- **Resilience**: Circuit breaker, retry mechanisms
- **Performance**: load balancing
- **Quick Releases**: Independent deployment capabilities

### Functional Requirements:
1. A book has only one author
2. Book issuance operations may not be atomic (as mentioned in requirements)
3. In-memory storage for development
4. Simple authentication model with predefined users

### Running the Application
1. Clone the repository
2. Navigate to the root directory
3. Run: `docker-compose up -d`
4. Access services:
   - API Gateway: http://localhost:8081
   - Eureka Server: http://localhost:8761
   - Book Service: http://localhost:8083
   - Issuer Service: http://localhost:8084
   - OAuth2 Server: http://localhost:9000

## Design Patterns Implemented
1. **Microservices Pattern**: Decomposition by business capability
2. **Service Discovery Pattern**: Eureka for service registration
3. **API Gateway Pattern**: Single entry point for all clients
4. **Database per Service**: Each service has its own database
5. **Circuit Breaker Pattern**: Resilience and fault tolerance
6. **Health Check Pattern**: Service health monitoring

## Technology Stack
- **Java**
- **Spring Boot**
- **Spring Cloud**
- **Circuit Breaker**
- **Database**: H2 (In-Memory)
- **Security**: OAuth2
- **Documentation**: Swagger/OpenAPI
- **Monitoring**: Prometheus & Grafana
- **Containerization**: Docker

## API Documentation
- Book Service Swagger: http://localhost:8081/swagger-ui.html
- Issue Service Swagger: http://localhost:8082/swagger-ui.html

## Monitoring
- Prometheus: http://localhost:9090
- Grafana: http://localhost:3000

![alt text](image.png)