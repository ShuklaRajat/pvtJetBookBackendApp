package com.privatejet.booking.mapper;

import com.privatejet.booking.dto.AircraftDTO;
import com.privatejet.booking.model.Aircraft;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

@Mapper(
    componentModel = "spring",
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
    unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface AircraftMapper {
    Aircraft toEntity(AircraftDTO dto);
    AircraftDTO toDTO(Aircraft entity);
    void updateAircraftFromDTO(AircraftDTO dto, @MappingTarget Aircraft entity);
}
