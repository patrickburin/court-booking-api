package com.courtbooking.booking;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class OpeningHours {

    private static final int WEEKDAY_OPENING_HOUR = 9;
    private static final int WEEKDAY_CLOSING_HOUR = 24;
    private static final int WEEKEND_OPENING_HOUR = 10;
    private static final int WEEKEND_CLOSING_HOUR = 18;

    public boolean isValid(LocalDateTime start, LocalDateTime end) {
        if (!isFullHour(start) || !isFullHour(end) || !end.isAfter(start)) {
            return false;
        }

        LocalDate day = start.toLocalDate();
        boolean weekend = isWeekend(day);
        int openingHour = weekend ? WEEKEND_OPENING_HOUR : WEEKDAY_OPENING_HOUR;
        int closingHour = weekend ? WEEKEND_CLOSING_HOUR : WEEKDAY_CLOSING_HOUR;

        LocalDateTime opening = day.atStartOfDay().plusHours(openingHour);
        LocalDateTime closing = day.atStartOfDay().plusHours(closingHour);

        return !start.isBefore(opening) && !end.isAfter(closing);
    }

    private boolean isFullHour(LocalDateTime time) {
        return time.getMinute() == 0 && time.getSecond() == 0 && time.getNano() == 0;
    }

    private boolean isWeekend(LocalDate day) {
        return day.getDayOfWeek() == DayOfWeek.SATURDAY || day.getDayOfWeek() == DayOfWeek.SUNDAY;
    }
}
