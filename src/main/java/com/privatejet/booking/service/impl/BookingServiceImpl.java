package com.privatejet.booking.service.impl;

import com.privatejet.booking.exception.BookingConflictException;
import com.privatejet.booking.exception.ResourceNotFoundException;
import com.privatejet.booking.model.Aircraft;
import com.privatejet.booking.model.Booking;
import com.privatejet.booking.model.BookingStatus;
import com.privatejet.booking.model.User;
import com.privatejet.booking.repository.AircraftRepository;
import com.privatejet.booking.repository.BookingRepository;
import com.privatejet.booking.repository.UserRepository;
import com.privatejet.booking.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final AircraftRepository aircraftRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + id));
    }

    @Override
    @Transactional
    public Booking createBooking(Booking booking) {
        // Validate user exists
        User user = userRepository.findById(booking.getUser().getId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + booking.getUser().getId()));
        
        // Validate aircraft exists and is available
        Aircraft aircraft = aircraftRepository.findById(booking.getAircraft().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Aircraft not found with id: " + booking.getAircraft().getId()));
        
        if (!aircraft.getIsAvailable()) {
            throw new IllegalStateException("Aircraft is not available for booking");
        }
        
        // Check for booking conflicts
        if (!isAircraftAvailable(aircraft.getId(), booking.getDepartureDateTime(), booking.getReturnDateTime())) {
            throw new BookingConflictException("Aircraft is already booked for the selected dates");
        }
        
        // Set the relationships
        booking.setUser(user);
        booking.setAircraft(aircraft);
        booking.setStatus(BookingStatus.PENDING);
        
        // Save the booking
        return bookingRepository.save(booking);
    }

    @Override
    @Transactional
    public Booking updateBooking(Long id, Booking bookingDetails) {
        Booking booking = getBookingById(id);
        
        // Only allow updates to certain fields
        booking.setDepartureAirport(bookingDetails.getDepartureAirport());
        booking.setArrivalAirport(bookingDetails.getArrivalAirport());
        booking.setNumberOfPassengers(bookingDetails.getNumberOfPassengers());
        
        // If dates are being updated, check for conflicts
        if (!booking.getDepartureDateTime().equals(bookingDetails.getDepartureDateTime()) ||
            !booking.getReturnDateTime().equals(bookingDetails.getReturnDateTime())) {
            
            if (!isAircraftAvailable(booking.getAircraft().getId(), 
                                   bookingDetails.getDepartureDateTime(), 
                                   bookingDetails.getReturnDateTime(), 
                                   booking.getId())) {
                throw new BookingConflictException("Aircraft is already booked for the selected dates");
            }
            
            booking.setDepartureDateTime(bookingDetails.getDepartureDateTime());
            booking.setReturnDateTime(bookingDetails.getReturnDateTime());
        }
        
        return bookingRepository.save(booking);
    }

    @Override
    @Transactional
    public void cancelBooking(Long id) {
        Booking booking = getBookingById(id);
        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new IllegalStateException("Booking is already cancelled");
        }
        
        booking.setStatus(BookingStatus.CANCELLED);
        bookingRepository.save(booking);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Booking> getUserBookings(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found with id: " + userId);
        }
        return bookingRepository.findByUserId(userId);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isAircraftAvailable(Long aircraftId, LocalDateTime startDate, LocalDateTime endDate) {
        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Start date must be before end date");
        }
        
        List<Booking> overlappingBookings = bookingRepository.findOverlappingBookings(
            aircraftId, startDate, endDate);
            
        return overlappingBookings.stream()
            .noneMatch(booking -> booking.getStatus() != BookingStatus.CANCELLED);
    }
    
    private boolean isAircraftAvailable(Long aircraftId, LocalDateTime startDate, LocalDateTime endDate, Long excludeBookingId) {
        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Start date must be before end date");
        }
        
        List<Booking> overlappingBookings = bookingRepository.findOverlappingBookings(
            aircraftId, startDate, endDate);
            
        return overlappingBookings.stream()
            .filter(booking -> !booking.getId().equals(excludeBookingId))
            .noneMatch(booking -> booking.getStatus() != BookingStatus.CANCELLED);
    }
}
