package com.privatejet.booking.repository;

import com.privatejet.booking.model.Aircraft;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AircraftRepository extends JpaRepository<Aircraft, Long> {
    List<Aircraft> findByIsAvailableTrue();
    boolean existsByRegistrationNumber(String registrationNumber);
}
