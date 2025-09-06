package com.privatejet.booking.mapper;

import com.privatejet.booking.dto.BookingDTO;
import com.privatejet.booking.model.Booking;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

@Mapper(
    componentModel = "spring",
    uses = {UserMapper.class, AircraftMapper.class},
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
    unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface BookingMapper {
    
    @Mapping(target = "user.id", source = "userId")
    @Mapping(target = "aircraft.id", source = "aircraftId")
    Booking toEntity(BookingDTO dto);
    
    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "aircraftId", source = "aircraft.id")
    BookingDTO toDTO(Booking entity);
    
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "aircraft", ignore = true)
    void updateBookingFromDTO(BookingDTO dto, @MappingTarget Booking entity);
}
