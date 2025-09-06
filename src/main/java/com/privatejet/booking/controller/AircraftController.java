package com.privatejet.booking.controller;

import com.privatejet.booking.dto.AircraftDTO;
import com.privatejet.booking.mapper.AircraftMapper;
import com.privatejet.booking.service.AircraftService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/aircrafts")
@RequiredArgsConstructor
public class AircraftController {

    private final AircraftService aircraftService;
    private final AircraftMapper aircraftMapper;

    @GetMapping
    public ResponseEntity<List<AircraftDTO>> getAllAircrafts() {
        List<AircraftDTO> aircrafts = aircraftService.getAllAircrafts().stream()
                .map(aircraftMapper::toDTO)
                .toList();
        return ResponseEntity.ok(aircrafts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AircraftDTO> getAircraftById(@PathVariable Long id) {
        return ResponseEntity.ok(aircraftMapper.toDTO(aircraftService.getAircraftById(id)));
    }

    @PostMapping
    public ResponseEntity<AircraftDTO> createAircraft(@Valid @RequestBody AircraftDTO aircraftDTO) {
        var createdAircraft = aircraftService.createAircraft(aircraftMapper.toEntity(aircraftDTO));
        return new ResponseEntity<>(aircraftMapper.toDTO(createdAircraft), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AircraftDTO> updateAircraft(
            @PathVariable Long id, 
            @Valid @RequestBody AircraftDTO aircraftDTO) {
        var aircraft = aircraftService.getAircraftById(id);
        aircraftMapper.updateAircraftFromDTO(aircraftDTO, aircraft);
        var updatedAircraft = aircraftService.updateAircraft(id, aircraft);
        return ResponseEntity.ok(aircraftMapper.toDTO(updatedAircraft));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAircraft(@PathVariable Long id) {
        aircraftService.deleteAircraft(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/available")
    public ResponseEntity<List<AircraftDTO>> getAvailableAircrafts() {
        List<AircraftDTO> availableAircrafts = aircraftService.getAvailableAircrafts().stream()
                .map(aircraftMapper::toDTO)
                .toList();
        return ResponseEntity.ok(availableAircrafts);
    }
}
