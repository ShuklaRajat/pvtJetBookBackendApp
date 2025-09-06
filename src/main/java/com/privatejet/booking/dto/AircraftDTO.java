package com.privatejet.booking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AircraftDTO {
    private Long id;
    
    @NotBlank(message = "Registration number is required")
    private String registrationNumber;
    
    @NotBlank(message = "Model is required")
    private String model;
    
    @NotNull(message = "Capacity is required")
    @Positive(message = "Capacity must be a positive number")
    private Integer capacity;
    
    @NotNull(message = "Range is required")
    @Positive(message = "Range must be a positive number")
    private Double rangeInNauticalMiles;
    
    @NotNull(message = "Availability status is required")
    private Boolean isAvailable;
}
