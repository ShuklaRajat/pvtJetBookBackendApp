package com.privatejet.booking.service.impl;

import com.privatejet.booking.exception.ResourceNotFoundException;
import com.privatejet.booking.model.Aircraft;
import com.privatejet.booking.repository.AircraftRepository;
import com.privatejet.booking.service.AircraftService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AircraftServiceImpl implements AircraftService {

    private final AircraftRepository aircraftRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Aircraft> getAllAircrafts() {
        return aircraftRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Aircraft getAircraftById(Long id) {
        return aircraftRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Aircraft not found with id: " + id));
    }

    @Override
    @Transactional
    public Aircraft createAircraft(Aircraft aircraft) {
        if (aircraftRepository.existsByRegistrationNumber(aircraft.getRegistrationNumber())) {
            throw new IllegalArgumentException("Aircraft with this registration number already exists");
        }
        return aircraftRepository.save(aircraft);
    }

    @Override
    @Transactional
    public Aircraft updateAircraft(Long id, Aircraft aircraftDetails) {
        Aircraft aircraft = getAircraftById(id);
        
        if (!aircraft.getRegistrationNumber().equals(aircraftDetails.getRegistrationNumber()) &&
            aircraftRepository.existsByRegistrationNumber(aircraftDetails.getRegistrationNumber())) {
            throw new IllegalArgumentException("Another aircraft with this registration number already exists");
        }
        
        aircraft.setRegistrationNumber(aircraftDetails.getRegistrationNumber());
        aircraft.setModel(aircraftDetails.getModel());
        aircraft.setCapacity(aircraftDetails.getCapacity());
        aircraft.setRangeInNauticalMiles(aircraftDetails.getRangeInNauticalMiles());
        aircraft.setAvailable(aircraftDetails.getIsAvailable());
        
        return aircraftRepository.save(aircraft);
    }

    @Override
    @Transactional
    public void deleteAircraft(Long id) {
        Aircraft aircraft = getAircraftById(id);
        aircraftRepository.delete(aircraft);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Aircraft> getAvailableAircrafts() {
        return aircraftRepository.findByIsAvailableTrue();
    }
}
