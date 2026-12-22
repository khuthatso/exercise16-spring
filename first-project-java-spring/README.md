# First Project Java Spring

## Description
A small Spring Boot web application (MVC). It has two endpoints:

- `GET /` returns a plain text message. The controller method uses `@ResponseBody`, so the returned String is written directly into the HTTP response instead of being treated as a view name.
- `GET /greeting?name=...` returns an HTML page rendered by Thymeleaf. The `name` request parameter is put in the `Model` and displayed in `greeting.html`, together with an image.

## Technologies
- Java 17
- Spring Boot (Spring Web / Spring MVC)
- Thymeleaf
- Lombok
- Maven

## How to run
1. Open `pom.xml` in IntelliJ IDEA as a project and reload Maven.
2. Run `FirstProjectJavaSpringApplication`.
3. Open `http://localhost:8080/` or `http://localhost:8080/greeting?name=Vistula`.

## Use cases

### 1. Plain text response (`@ResponseBody`)
Request: `GET http://localhost:8080/`

![Plain text response](screenshots/task1-hello.png)

### 2. HTML view with a request parameter
Request: `GET http://localhost:8080/greeting?name=Vistula`

![Greeting page](screenshots/task1-greeting.png)
