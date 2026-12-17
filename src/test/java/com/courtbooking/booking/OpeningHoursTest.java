package com.courtbooking.booking;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OpeningHoursTest {

    // 2026-12-16 is a Wednesday, 2026-12-19 is a Saturday
    private final OpeningHours openingHours = new OpeningHours();

    @Test
    void shouldAcceptWeekdayBookingAt9am() {
        LocalDateTime start = LocalDateTime.of(2026, 12, 16, 9, 0);
        LocalDateTime end = LocalDateTime.of(2026, 12, 16, 10, 0);

        assertTrue(openingHours.isValid(start, end));
    }

    @Test
    void shouldRejectWeekdayBookingAt8am() {
        LocalDateTime start = LocalDateTime.of(2026, 12, 16, 8, 0);
        LocalDateTime end = LocalDateTime.of(2026, 12, 16, 9, 0);

        assertFalse(openingHours.isValid(start, end));
    }

    @Test
    void shouldRejectSaturdayBookingAt9am() {
        LocalDateTime start = LocalDateTime.of(2026, 12, 19, 9, 0);
        LocalDateTime end = LocalDateTime.of(2026, 12, 19, 10, 0);

        assertFalse(openingHours.isValid(start, end));
    }
}
