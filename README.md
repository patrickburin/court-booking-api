# Court Booking API

REST API for booking sports courts (sand, tennis and multi-sport courts for futsal and volleyball).

This is a study project for practicing unit and integration testing with **JUnit 5** and **Mockito**.

## Tech stack

- Java 21
- Spring Boot 4.2 (Web MVC, Data JPA, Validation)
- H2 (in-memory database)
- Lombok
- Maven

## Running

```bash
./mvnw spring-boot:run
```

## Testing

```bash
./mvnw test
```

## Roadmap

- [x] Project setup
- [ ] Pure business rules with JUnit (pricing, booking duration, time conflicts)
- [ ] `BookingService` with Mockito (court validation, notifications, cancellation fee with `Clock`)
- [ ] Controllers, DTOs, error handling and `@WebMvcTest`
- [ ] Docker: PostgreSQL with Compose, Testcontainers and Dockerfile
- [ ] GitHub Actions and JaCoCo coverage
