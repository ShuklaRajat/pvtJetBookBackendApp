package com.privatejet.booking.service;

import com.privatejet.booking.model.Booking;

import java.time.LocalDateTime;
import java.util.List;

public interface BookingService {
    List<Booking> getAllBookings();
    Booking getBookingById(Long id);
    Booking createBooking(Booking booking);
    Booking updateBooking(Long id, Booking booking);
    void cancelBooking(Long id);
    List<Booking> getUserBookings(Long userId);
    boolean isAircraftAvailable(Long aircraftId, LocalDateTime startDate, LocalDateTime endDate);
}
