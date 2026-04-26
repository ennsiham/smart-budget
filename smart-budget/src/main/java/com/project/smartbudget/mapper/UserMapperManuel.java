package com.project.smartbudget.mapper;

import com.project.smartbudget.dto.UserDto;
import com.project.smartbudget.dto.UserResponseDto;
import com.project.smartbudget.entities.User;

public class UserMapperManuel {
    private Long id;

    private String name;
    private String email;
    private String password;

    public static User toEntity(UserDto dto){
        User user = new User();

        user.setId(dto.getId());
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());

        return user;
    }

    public static UserResponseDto toDto(User user){
        UserResponseDto dto = new UserResponseDto();

        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setPassword(user.getPassword());

        return dto;
    }
}
