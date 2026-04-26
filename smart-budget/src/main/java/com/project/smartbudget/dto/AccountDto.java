package com.project.smartbudget.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.project.smartbudget.entities.AccountType;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class AccountDto {


    @NotBlank(message = "Account name is required")
    private String title;
    @JsonProperty("account_type")
    private AccountType type_account;

    @Positive(message = "Balance must be positive")
    private Double balance;
    private Long idUser;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public AccountType getType_account() {
        return type_account;
    }

    public void setType_account(AccountType type_account) {
        this.type_account = type_account;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public Long getIdUser() {
        return idUser;
    }

    public void setIdUser(Long idUser) {
        this.idUser = idUser;
    }
}
