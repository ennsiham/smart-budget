package com.project.smartbudget.controller;

import com.project.smartbudget.dto.AccountDto;
import com.project.smartbudget.dto.AccountResponseDto;
import com.project.smartbudget.entities.Account;
import com.project.smartbudget.service.AccountService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public AccountResponseDto createAccount(@Valid @RequestBody AccountDto account){
       return accountService.createAccount(account);
    }

    @GetMapping
    public Page<AccountResponseDto> getAccounts(Pageable pageable){
        return accountService.getAllAccounts(pageable);
    }

//    @GetMapping
//    public PageResponse<AccountResponseDto> getAccounts(
//            @RequestParam int page,
//            @RequestParam int size
//    ) {
//        return accountService.getAccounts(page, size);
//    }

    @GetMapping("/search")
    public Page<AccountResponseDto> searchAccounts(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Double minBalance,
            Pageable pageable) {

        return accountService.searchAccounts(name, minBalance, pageable);
    }
    @DeleteMapping("/{idAccount}")
    //@PreAuthorize("hasRole('ADMIN')")
    public void deleteAccount(@PathVariable Long idAccount){
        accountService.deleteAccount(idAccount);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public Account updateAccount(@PathVariable Long id,@RequestBody Account account){
        return accountService.updateAccountById(id, account);
    }

    @PatchMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public AccountResponseDto updatePartiel(@PathVariable Long id, @RequestBody AccountDto account){
        return accountService.updatePartielMapper(id, account);
    }
}
