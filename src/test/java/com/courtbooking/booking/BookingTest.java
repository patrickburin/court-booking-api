package com.courtbooking.booking;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BookingTest {

    @Test
    void shouldConflictWhenTimesOverlap() {
        Booking booking = bookingFrom(18, 20);

        assertTrue(booking.conflictsWith(at(19), at(21)));
    }

    @Test
    void shouldNotConflictWhenBookingsAreBackToBack() {
        Booking booking = bookingFrom(18, 19);

        assertFalse(booking.conflictsWith(at(19), at(20)));
    }

    @Test
    void shouldNotConflictWhenBookingIsCancelled() {
        Booking booking = bookingFrom(18, 20);
        booking.setStatus(BookingStatus.CANCELLED);

        assertFalse(booking.conflictsWith(at(18), at(20)));
    }

    private Booking bookingFrom(int startHour, int endHour) {
        Booking booking = new Booking();
        booking.setStartTime(at(startHour));
        booking.setEndTime(at(endHour));
        return booking;
    }

    private LocalDateTime at(int hour) {
        return LocalDateTime.of(2026, 12, 16, hour, 0);
    }
}
