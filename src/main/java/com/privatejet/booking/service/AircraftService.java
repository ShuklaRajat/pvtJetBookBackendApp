package com.privatejet.booking.service;

import com.privatejet.booking.model.Aircraft;

import java.util.List;

public interface AircraftService {
    List<Aircraft> getAllAircrafts();
    Aircraft getAircraftById(Long id);
    Aircraft createAircraft(Aircraft aircraft);
    Aircraft updateAircraft(Long id, Aircraft aircraft);
    void deleteAircraft(Long id);
    List<Aircraft> getAvailableAircrafts();
}
