package com.project.smartbudget.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.project.smartbudget.entities.Account;
import com.project.smartbudget.entities.Role;
import jakarta.persistence.Column;

import java.util.List;

public class UserDto {

    private Long id;

    private String name;
    @Column(unique = true)
    private String email;
    private String password;
    @JsonProperty("role")
    private Role role;

    private List<Account> accounts;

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

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public List<Account> getAccounts() {
        return accounts;
    }

    public void setAccounts(List<Account> accounts) {
        this.accounts = accounts;
    }
}
