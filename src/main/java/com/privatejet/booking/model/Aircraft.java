package com.privatejet.booking.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "aircrafts")
public class Aircraft {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true)
    private String registrationNumber;
    
    @Column(nullable = false)
    private String model;
    
    @Column(nullable = false)
    private Integer capacity;
    
    @Column(nullable = false)
    private Double rangeInNauticalMiles;
    
    @Column(nullable = false)
    private Boolean isAvailable;
}
