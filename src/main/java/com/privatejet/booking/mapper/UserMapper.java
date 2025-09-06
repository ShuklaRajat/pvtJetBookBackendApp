package com.privatejet.booking.mapper;

import com.privatejet.booking.dto.UserDTO;
import com.privatejet.booking.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

@Mapper(
    componentModel = "spring",
    nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
    unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface UserMapper {
    User toEntity(UserDTO dto);
    UserDTO toDTO(User entity);
    void updateUserFromDTO(UserDTO dto, @MappingTarget User entity);
}
