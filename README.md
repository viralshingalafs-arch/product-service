# Product Service

Spring Boot microservice for managing products. REST API with PostgreSQL database.

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- PostgreSQL 12+ (or any recent version)

## Setup

### Database

First, create the database:

```sql
CREATE DATABASE productdb;
CREATE USER product_user WITH PASSWORD 'product_password';
GRANT ALL PRIVILEGES ON DATABASE productdb TO product_user;
```

Update the connection details in `src/main/resources/application.yml` if you used different credentials.

### Running the Application

```bash
mvn spring-boot:run
```

Or build and run the JAR:

```bash
mvn clean package
java -jar target/product-service-1.0.0.jar
```

The service starts on `http://localhost:8080`.

## API Endpoints

### Get All Products
```
GET /api/products
```

Returns a list of all products:
```json
[
  { "id": 1, "name": "Laptop" },
  { "id": 2, "name": "Mobile" }
]
```

### Create Product
```
POST /api/products
Content-Type: application/json

{
  "name": "New Product"
}
```

Returns the created product with generated ID.

### Get Product by ID
```
GET /api/products/{id}
```

## Project Structure

```
src/main/java/com/example/product/
├── controller/         # REST controllers
├── service/           # Business logic
├── repository/        # Data access layer
├── entity/            # JPA entities
├── dto/              # Data transfer objects
├── exception/        # Custom exceptions
├── config/           # Configuration classes
└── util/             # Utilities
```

## Configuration

The main config is in `application.yml`. Key settings:

- Database connection (PostgreSQL)
- JPA/Hibernate settings
- Server port (default 8080)
- Logging levels

Hibernate is set to `update` mode, so it'll create/update tables automatically on startup.

## Initial Data

The app seeds 20 dummy products on first startup using JavaFaker. If products already exist in the database, it skips the seeding.

## Error Handling

All exceptions are handled globally by `GlobalExceptionHandler`. Errors return a consistent format:

```json
{
  "status": 400,
  "error": "Bad Request",
  "message": "Product name is required",
  "timestamp": "2024-01-15T10:30:00",
  "path": "/api/products"
}
```

## CORS

CORS is configured to allow requests from `http://localhost:3000` and `http://localhost:3001`. Update `CorsConfig.java` if you need different origins.

## Logging

Uses SLF4J with Logback (via Spring Boot). Log levels are configured in `application.yml`. SQL queries are logged in development mode.

## Testing

```bash
mvn test
```

## Building

```bash
mvn clean package
```

The JAR will be in `target/product-service-1.0.0.jar`.

## Troubleshooting

**Connection refused?** Check PostgreSQL is running and credentials are correct.

**Port 8080 in use?** Change `server.port` in `application.yml`.

**Tables not created?** Check Hibernate logs and database connection. Make sure the user has CREATE privileges.

**CORS issues?** Verify the frontend URL matches what's in `CorsConfig.java`.
