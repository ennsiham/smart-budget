package com.project.smartbudget.controller;


import com.project.smartbudget.dto.AccountDto;
import com.project.smartbudget.dto.AccountResponseDto;
import com.project.smartbudget.dto.UserDto;
import com.project.smartbudget.dto.UserResponseDto;
import com.project.smartbudget.entities.Account;
import com.project.smartbudget.entities.User;
import com.project.smartbudget.service.AccountService;
import com.project.smartbudget.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private AccountService accountService;

    @GetMapping
    public List<UserResponseDto> getUsers(User user){
        return userService.getUsers();
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponseDto createUser(@RequestBody UserDto user)
    {
        return userService.createUser(user);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteUserById(@PathVariable Long id){
        userService.deleteUserById(id);
        return "user deleted";
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponseDto updateUser(@PathVariable Long id, @RequestBody UserDto user){
        return userService.updateUser(id, user);
    }

//    @PatchMapping("/{id}")
//    public UserResponseDto updateUserPartiel(@PathVariable Long id, @RequestBody UserDto dto){
//        return userService.updateUserPartiel(id, dto);
//    }

    @PatchMapping("/{id}")
    public UserResponseDto updateUserPartiel(@PathVariable Long id, @RequestBody UserDto dto){
        return userService.patchUser(id, dto);
    }

    @GetMapping("/admin")
    @PreAuthorize("hasRole('ADMIN')")
    public String adminOnly() {
        return "Admin area";
    }
    @GetMapping("/user")
    @PreAuthorize("hasRole('USER')")
    public String userOnly() {
        return "User area";
    }

    @GetMapping("/my-accounts")
    public List<AccountResponseDto> getMyAccounts() {
        return accountService.getAccountsForCurrentUser();
    }
}
