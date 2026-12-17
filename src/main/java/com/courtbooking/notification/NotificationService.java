package com.courtbooking.notification;

import com.courtbooking.booking.Booking;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    public void notifyConfirmed(Booking booking) {
        System.out.println("Booking confirmed for " + booking.getCustomerName());
    }
}
