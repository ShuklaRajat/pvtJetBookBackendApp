package com.privatejet.booking.repository;

import com.privatejet.booking.model.Booking;
import com.privatejet.booking.model.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUserId(Long userId);
    List<Booking> findByAircraftIdAndStatusIn(
            Long aircraftId,
            List<BookingStatus> statuses);
    
    @Query("SELECT b FROM Booking b WHERE " +
           "b.aircraft.id = :aircraftId AND " +
           "((b.departureDateTime BETWEEN :startDate AND :endDate) OR " +
           "(b.returnDateTime BETWEEN :startDate AND :endDate) OR " +
           "(b.departureDateTime <= :startDate AND b.returnDateTime >= :endDate))")
    List<Booking> findOverlappingBookings(
            @Param("aircraftId") Long aircraftId,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate);
    
    boolean existsByIdAndUserId(Long id, Long userId);
}
