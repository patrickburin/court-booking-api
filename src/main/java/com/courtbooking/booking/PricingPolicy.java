package com.courtbooking.booking;

import java.time.DayOfWeek;
import java.time.LocalDateTime;

public class PricingPolicy {

    private static final int PEAK_START_HOUR = 18;
    private static final int PEAK_END_HOUR = 22;
    private static final double SURCHARGE = 0.20;

    public double calculate(double hourlyPrice, LocalDateTime start, LocalDateTime end) {
        double total = 0;

        for (LocalDateTime hour = start; hour.isBefore(end); hour = hour.plusHours(1)) {
            total += priceForHour(hourlyPrice, hour);
        }

        return total;
    }

    private double priceForHour(double hourlyPrice, LocalDateTime hour) {
        if (isWeekend(hour) || isPeakHour(hour)) {
            return hourlyPrice * (1 + SURCHARGE);
        }
        return hourlyPrice;
    }

    private boolean isPeakHour(LocalDateTime hour) {
        return hour.getHour() >= PEAK_START_HOUR && hour.getHour() < PEAK_END_HOUR;
    }

    private boolean isWeekend(LocalDateTime hour) {
        return hour.getDayOfWeek() == DayOfWeek.SATURDAY || hour.getDayOfWeek() == DayOfWeek.SUNDAY;
    }
}
