# Todo Microservices with Consolidated Swagger UI

Java 8, Spring Boot 2.7, Spring Cloud Gateway, OpenFeign, and Springdoc OpenAPI.

## Modules
- `discovery-server`: Eureka registry on port 8761
- `todo-service`: Todo API on port 8081
- `notification-service`: mocked notification endpoint on port 8082
- `api-gateway`: API routes and combined Swagger UI on port 8080

## Eclipse setup
Extract the ZIP, then import each folder (`discovery-server`, `todo-service`, `notification-service`, `api-gateway`) using **File > Import > Maven > Existing Maven Projects**. Run `DiscoveryServerApplication`, `NotificationServiceApplication`, `TodoServiceApplication`, and `ApiGatewayApplication` in that order.

Combined Swagger UI: http://localhost:8080/swagger-ui.html
Eureka dashboard: http://localhost:8761

Test by POSTing `{"title":"Finish MCA assignment"}` to `http://localhost:8080/todos` with `Content-Type: application/json`. Email is mocked; Todo data is in memory. This starter has not been run in your local environment.
