package com.courtbooking.booking;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PricingPolicyTest {

    // 2026-12-16 is a Wednesday, 2026-12-19 is a Saturday
    private final PricingPolicy pricingPolicy = new PricingPolicy();

    @Test
    void shouldChargeNormalPriceOnWeekdayOutsidePeak() {
        LocalDateTime start = LocalDateTime.of(2026, 12, 16, 10, 0);
        LocalDateTime end = LocalDateTime.of(2026, 12, 16, 11, 0);

        double price = pricingPolicy.calculate(100.0, start, end);

        assertEquals(100.0, price, 0.001);
    }

    @Test
    void shouldAddTwentyPercentOnPeakHour() {
        LocalDateTime start = LocalDateTime.of(2026, 12, 16, 19, 0);
        LocalDateTime end = LocalDateTime.of(2026, 12, 16, 20, 0);

        double price = pricingPolicy.calculate(100.0, start, end);

        assertEquals(120.0, price, 0.001);
    }

    @Test
    void shouldAddTwentyPercentOnWeekend() {
        LocalDateTime start = LocalDateTime.of(2026, 12, 19, 10, 0);
        LocalDateTime end = LocalDateTime.of(2026, 12, 19, 11, 0);

        double price = pricingPolicy.calculate(100.0, start, end);

        assertEquals(120.0, price, 0.001);
    }

    @Test
    void shouldPriceEachHourSeparately() {
        LocalDateTime start = LocalDateTime.of(2026, 12, 16, 17, 0);
        LocalDateTime end = LocalDateTime.of(2026, 12, 16, 19, 0);

        double price = pricingPolicy.calculate(100.0, start, end);

        assertEquals(220.0, price, 0.001);
    }
}
