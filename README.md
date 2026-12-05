# Exercise 16 - First two Spring Framework apps

- `first-project-java-spring/`  Task 1 (Controller, @ResponseBody, Thymeleaf view)
  Run, then open: http://localhost:8080/  and  http://localhost:8080/greeting?name=Vistula
  (replace static/images/vistula.png with the real Vistula logo)

- `first-rest-api-spring/`  Task 2.A - 2.H (REST API, Swagger, exceptions, PUT, GET all, DELETE, H2 + JPA)
  Swagger UI : http://localhost:8080/swagger-ui/index.html
  API docs   : http://localhost:8080/v3/api-docs
  H2 console : http://localhost:8080/console   (JDBC URL: jdbc:h2:mem:testdb, user: sa, empty password)
  Example requests: first-rest-api-spring/requests.http

Open each folder in IntelliJ (File > Open > pom.xml), let Maven reload, run the *Application class.
Needs Java 17+.
