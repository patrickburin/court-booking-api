package com.courtbooking.booking;

import com.courtbooking.court.Court;
import com.courtbooking.court.CourtService;
import com.courtbooking.notification.NotificationService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    // 2026-12-16 is a Wednesday
    private static final LocalDateTime START = LocalDateTime.of(2026, 12, 16, 18, 0);
    private static final LocalDateTime END = LocalDateTime.of(2026, 12, 16, 19, 0);

    @Mock
    private CourtService courtService;

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private NotificationService notificationService;

    @InjectMocks
    private BookingService bookingService;

    @Test
    void shouldSaveAndNotifyWhenBookingIsValid() {
        Court court = new Court();
        when(courtService.findById(1L)).thenReturn(court);
        when(bookingRepository.findByCourtId(1L)).thenReturn(List.of());
        when(bookingRepository.save(any(Booking.class))).thenAnswer(invocation -> invocation.getArgument(0));

        Booking booking = bookingService.book(1L, "Patrick", START, END);

        verify(bookingRepository).save(booking);
        verify(notificationService).notifyConfirmed(booking);
    }

    @Test
    void shouldNotSaveOrNotifyWhenCourtIsInactive() {
        Court court = new Court();
        court.setActive(false);
        when(courtService.findById(1L)).thenReturn(court);

        assertThrows(BookingNotAllowedException.class, () -> bookingService.book(1L, "Patrick", START, END));

        verify(bookingRepository, never()).save(any());
        verify(notificationService, never()).notifyConfirmed(any());
    }

    @Test
    void shouldNotNotifyWhenTimeSlotIsTaken() {
        Booking existing = new Booking();
        existing.setStartTime(START);
        existing.setEndTime(END);
        when(courtService.findById(1L)).thenReturn(new Court());
        when(bookingRepository.findByCourtId(1L)).thenReturn(List.of(existing));

        assertThrows(BookingNotAllowedException.class, () -> bookingService.book(1L, "Patrick", START, END));

        verify(notificationService, never()).notifyConfirmed(any());
    }
}
