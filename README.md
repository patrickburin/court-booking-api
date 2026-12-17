# Court Booking API

Booking for sports courts (sand, tennis and multi-sport courts for futsal and volleyball).

This is a minimal study project with a few simple examples of unit tests with **JUnit 5** and **Mockito**. It has no REST endpoints: only the domain classes, services and their tests.

## Tech stack

- Java 21
- Spring Boot 4.2 (Data JPA)
- H2 (in-memory database)
- Lombok
- Maven

## Business rules

- **Opening hours:** Monday to Friday from 9 am to midnight; Saturday and Sunday from 10 am to 6 pm. Bookings start on the hour and last one or more full hours.
- **Pricing:** the court's hourly price, plus 20% on weekday peak hours (6 pm to 10 pm) and 20% on weekends. Each hour is priced separately.
- **Conflicts:** two bookings on the same court conflict only if their times overlap. Back-to-back bookings and cancelled bookings never conflict.
- **Booking:** rejected if the court is inactive, outside opening hours or in conflict with another booking. A confirmed booking is saved and a notification is sent.

## Project structure

```
com.courtbooking
├── court          Court, CourtType, CourtRepository, CourtService
├── booking        Booking, BookingRepository, BookingService, OpeningHours, PricingPolicy
└── notification   NotificationService
```

## Testing

```bash
./mvnw test
```

The build uses JDK 21 through Maven Toolchains, so `~/.m2/toolchains.xml` must list a JDK 21.

**Plain JUnit** (business rules, no Spring, no mocks)

- `PricingPolicyTest`: normal price, peak hour and weekend surcharge, hour-by-hour pricing
- `OpeningHoursTest`: weekday and weekend opening hours
- `BookingTest`: time slot conflicts

**Mockito** (services with mocked dependencies)

- `CourtServiceTest`: find, not found, deactivate
- `BookingServiceTest`: valid booking is saved and notified; inactive court and taken slot are rejected
