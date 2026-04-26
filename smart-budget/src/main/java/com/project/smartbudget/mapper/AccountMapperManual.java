package com.project.smartbudget.mapper;

import com.project.smartbudget.dto.AccountDto;
import com.project.smartbudget.dto.AccountResponseDto;
import com.project.smartbudget.entities.Account;
import com.project.smartbudget.entities.User;

public class AccountMapperManual {

    //DTO To Entity
    public static Account toEntity(AccountDto dto, User user){
        Account account = new Account();

        account.setUser(user);
        account.setType_account(dto.getType_account());
        account.setTitle(dto.getTitle());
        account.setBalance(dto.getBalance());

        return account;

    }

    //Entity to Dto
    public static AccountResponseDto toDto(Account account){
        AccountResponseDto dto = new AccountResponseDto();
        User user = new User();

        dto.setBalance(account.getBalance());
        dto.setTitle(account.getTitle());
        dto.setType_account(account.getType_account());
        dto.setIdUser(account.getUser().getId());

        return dto;
    }
}
