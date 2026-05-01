package com.project.smartbudget.dto;

import com.project.smartbudget.entities.Account;
import com.project.smartbudget.entities.Role;
import java.util.List;

public class UserResponseDto {

    private Long id;

    private String name;
    private String email;
    private String password;
    private Role role;

    private List<AccountResponseDto> accounts;

    public List<AccountResponseDto> getAccounts() {
        return accounts;
    }

    public void setAccounts(List<AccountResponseDto> accounts) {
        this.accounts = accounts;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
