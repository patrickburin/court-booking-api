# Court Booking API

Booking for sports courts (sand, tennis and multi-sport courts for futsal and volleyball).

This is a minimal study project with a few simple examples of unit tests with **JUnit 5** and **Mockito**.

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

The build uses JDK 21 through Maven Toolchains, so `~/.m2/toolchains.xml` must list a JDK 21.

## Tests

**Plain JUnit** (business rules, no Spring, no mocks)

- `PricingPolicyTest`: normal price, peak hour and weekend surcharge, hour-by-hour pricing
- `OpeningHoursTest`: weekday and weekend opening hours
- `BookingTest`: time slot conflicts

**Mockito** (services with mocked dependencies)

- `CourtServiceTest`: find, not found, deactivate
- `BookingServiceTest`: valid booking is saved and notified; inactive court and taken slot are rejected
