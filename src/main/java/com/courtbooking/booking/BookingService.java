package com.courtbooking.booking;

import com.courtbooking.court.Court;
import com.courtbooking.court.CourtService;
import com.courtbooking.notification.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final CourtService courtService;
    private final BookingRepository bookingRepository;
    private final NotificationService notificationService;

    private final OpeningHours openingHours = new OpeningHours();
    private final PricingPolicy pricingPolicy = new PricingPolicy();

    public Booking book(Long courtId, String customerName, LocalDateTime start, LocalDateTime end) {
        Court court = courtService.findById(courtId);

        if (!court.isActive()) {
            throw new BookingNotAllowedException("Court is inactive");
        }
        if (!openingHours.isValid(start, end)) {
            throw new BookingNotAllowedException("Outside opening hours");
        }
        boolean hasConflict = bookingRepository.findByCourtId(courtId).stream()
                .anyMatch(existing -> existing.conflictsWith(start, end));
        if (hasConflict) {
            throw new BookingNotAllowedException("Time slot already booked");
        }

        Booking booking = new Booking();
        booking.setCourt(court);
        booking.setCustomerName(customerName);
        booking.setStartTime(start);
        booking.setEndTime(end);
        booking.setPrice(pricingPolicy.calculate(court.getHourlyPrice(), start, end));

        Booking saved = bookingRepository.save(booking);
        notificationService.notifyConfirmed(saved);
        return saved;
    }
}
