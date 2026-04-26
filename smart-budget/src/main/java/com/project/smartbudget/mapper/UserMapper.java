package com.project.smartbudget.mapper;

import com.project.smartbudget.dto.UserDto;
import com.project.smartbudget.dto.UserResponseDto;
import com.project.smartbudget.entities.User;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface UserMapper {

    //post
    User toEntity(UserDto dto);

    //get
    @Mapping(source = "role", target = "role")
    UserResponseDto toDto(User user);

    // 🔥 PATCH automatique (ignore les null)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateUserFromDto(UserDto dto, @MappingTarget User user);
}