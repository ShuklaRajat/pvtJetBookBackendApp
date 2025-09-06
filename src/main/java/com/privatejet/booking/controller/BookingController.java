package com.privatejet.booking.controller;

import com.privatejet.booking.dto.BookingDTO;
import com.privatejet.booking.mapper.BookingMapper;
import com.privatejet.booking.service.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;
    private final BookingMapper bookingMapper;

    @GetMapping
    public ResponseEntity<List<BookingDTO>> getAllBookings() {
        List<BookingDTO> bookings = bookingService.getAllBookings().stream()
                .map(bookingMapper::toDTO)
                .toList();
        return ResponseEntity.ok(bookings);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookingDTO> getBookingById(@PathVariable Long id) {
        return ResponseEntity.ok(bookingMapper.toDTO(bookingService.getBookingById(id)));
    }

    @PostMapping
    public ResponseEntity<BookingDTO> createBooking(@Valid @RequestBody BookingDTO bookingDTO) {
        var createdBooking = bookingService.createBooking(bookingMapper.toEntity(bookingDTO));
        return new ResponseEntity<>(bookingMapper.toDTO(createdBooking), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookingDTO> updateBooking(
            @PathVariable Long id,
            @Valid @RequestBody BookingDTO bookingDTO) {
        var booking = bookingService.getBookingById(id);
        bookingMapper.updateBookingFromDTO(bookingDTO, booking);
        var updatedBooking = bookingService.updateBooking(id, booking);
        return ResponseEntity.ok(bookingMapper.toDTO(updatedBooking));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelBooking(@PathVariable Long id) {
        bookingService.cancelBooking(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<BookingDTO>> getUserBookings(@PathVariable Long userId) {
        List<BookingDTO> userBookings = bookingService.getUserBookings(userId).stream()
                .map(bookingMapper::toDTO)
                .toList();
        return ResponseEntity.ok(userBookings);
    }

    @GetMapping("/check-availability")
    public ResponseEntity<Boolean> checkAircraftAvailability(
            @RequestParam Long aircraftId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        
        boolean isAvailable = bookingService.isAircraftAvailable(aircraftId, startDate, endDate);
        return ResponseEntity.ok(isAvailable);
    }
}
