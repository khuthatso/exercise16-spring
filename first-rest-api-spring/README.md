# First REST API Spring

## Description
A REST API (backend only) for managing products. Products are stored in an in-memory H2 database through Spring Data JPA and Hibernate. The API is documented with Swagger UI.

The code is split into layers:

- `api` - `ProductController` and the request/response classes
- `service` - `ProductService` (business logic)
- `repository` - `ProductRepository` (Spring Data JPA)
- `domain` - the `Product` entity
- `support` - `ProductMapper`, exception classes and the `@ControllerAdvice` that turns `ProductNotFoundException` into a 404 response

## Endpoints

| Method | URL | Description | Success status |
|---|---|---|---|
| POST | `/api/v1/products` | Create a product | 201 Created |
| GET | `/api/v1/products/{id}` | Find a product by id | 200 OK |
| GET | `/api/v1/products` | List all products | 200 OK |
| PUT | `/api/v1/products/{id}` | Update a product | 200 OK |
| DELETE | `/api/v1/products/{id}` | Delete a product | 204 No Content |

A request for an id that does not exist returns 404 with a JSON message.

## Technologies
- Java 17
- Spring Boot (Spring Web)
- Spring Data JPA and Hibernate
- H2 Database (in memory)
- springdoc OpenAPI / Swagger UI
- Maven

## How to run
1. Open `pom.xml` in IntelliJ IDEA as a project and reload Maven.
2. Run `FirstRestApiSpringApplication`.
3. Swagger UI: `http://localhost:8080/swagger-ui/index.html`
4. H2 console: `http://localhost:8080/console` (JDBC URL `jdbc:h2:mem:testdb`, user `sa`, empty password)

## Use cases

### 1. Swagger UI with all endpoints
![Swagger UI](screenshots/task2-swagger.png)

### 2. Create a product (201 Created)
![POST](screenshots/task2-post-201.png)

### 3. Get a product by id (200 OK)
![GET by id](screenshots/task2-get-200.png)

### 4. Update a product (200 OK)
![PUT](screenshots/task2-put-200.png)

### 5. List all products (200 OK)
![GET all](screenshots/task2-get-all-200.png)

### 6. Delete a product (204 No Content)
![DELETE](screenshots/task2-delete-204.png)

### 7. Product not found (404)
![404](screenshots/task2-not-found-404.png)

### 8. Data in the H2 database
`SELECT * FROM PRODUCTS`

![H2 console](screenshots/task2-h2-products.png)
