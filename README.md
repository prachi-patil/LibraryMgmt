# LibraryMgmt

Basic Spring Boot + Spring Data JPA project (Java).

## Run

```bash
mvn spring-boot:run
```

## Example endpoints

- `GET /api/todos`
- `POST /api/todos` with JSON: `{ "title": "Buy milk" }`
- `PATCH /api/todos/{id}/toggle`
- `DELETE /api/todos/{id}`

## H2 console

- `GET /h2-console`
- JDBC URL: `jdbc:h2:mem:demo`

