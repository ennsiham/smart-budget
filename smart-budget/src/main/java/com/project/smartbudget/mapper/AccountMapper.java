package com.project.smartbudget.mapper;


import com.project.smartbudget.dto.AccountDto;
import com.project.smartbudget.dto.AccountResponseDto;
import com.project.smartbudget.dto.UserDto;
import com.project.smartbudget.entities.Account;
import com.project.smartbudget.entities.User;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface AccountMapper {

    @Mapping(target = "user", source = "user")
    Account toEntity(AccountDto dto, User user);

    AccountResponseDto toDto(Account account);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateAccountFromDto(AccountDto dto, @MappingTarget Account account);



}
