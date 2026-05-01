package com.project.smartbudget.service;

import com.project.smartbudget.dto.AccountDto;
import com.project.smartbudget.dto.AccountResponseDto;
import com.project.smartbudget.entities.Account;
import com.project.smartbudget.entities.User;
import com.project.smartbudget.exception.UserNotFoundException;
import com.project.smartbudget.mapper.AccountMapper;
import com.project.smartbudget.mapper.AccountMapperManual;
import com.project.smartbudget.repository.AccountRepository;
import com.project.smartbudget.repository.UserRepository;
import com.project.smartbudget.util.AccountSpecification;
import com.project.smartbudget.util.PageResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AccountMapper accountMapper;

//    public AccountResponseDto createAccount(AccountDto dto) {
//
//        // 🔥 récupérer user proprement
//        User user = userRepository.findById(dto.getIdUser())
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        Account account = AccountMapperManual.toEntity(dto, user);
//        account.setUser(user);
//
//        account = accountRepository.save(account);
//
//        return AccountMapperManual.toDto(account);
//    }

    public AccountResponseDto createAccount(AccountDto dto) {

        // 🔥 récupérer user proprement
        User user = userRepository.findById(dto.getIdUser())
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        Account account = accountMapper.toEntity(dto, user);
        account.setUser(user);

        account = accountRepository.save(account);

        return accountMapper.toDto(account);
    }
    public Page<AccountResponseDto> getAllAccounts(Pageable pageable){

        Page<Account> accounts = accountRepository.findAll( pageable);

        return accounts.map(accountMapper::toDto);

    }

    public Account updateAccountById(Long id, Account newAccount){
        Account account = accountRepository.findById(id).orElseThrow(
                ()-> new RuntimeException("account not found")
        );

        if (newAccount.getUser() != null) {

            Long userId = newAccount.getUser().getId();

            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new UserNotFoundException("User not found"));

            account.setUser(user);
        }
        account.setType_account(newAccount.getType_account());
        account.setBalance(newAccount.getBalance());
        account.setTitle(newAccount.getTitle());

        return accountRepository.save(account);
    }

        public AccountResponseDto updatePartielById(Long id, AccountDto newAccount){
            Account account = accountRepository.findById(id).orElseThrow(
                    () -> new RuntimeException("account not found")
            );
            if(newAccount.getBalance() != null){
                account.setBalance(newAccount.getBalance());
            }
            if(newAccount.getType_account() != null){
                account.setType_account(newAccount.getType_account());
            }
            if(newAccount.getTitle() != null){
                account.setTitle(newAccount.getTitle());
            }
            if(newAccount.getIdUser() != null){

                User user = userRepository.findById(newAccount.getIdUser()).orElseThrow(
                        ()-> new UserNotFoundException("user not found")
                );

            }
             accountRepository.save(account);
            return AccountMapperManual.toDto(account);
        }

    public AccountResponseDto updatePartielMapper(Long id, AccountDto newAccount){
        Account account = accountRepository.findById(id).orElseThrow(
                () -> new RuntimeException("account not found")
        );
      accountMapper.updateAccountFromDto(newAccount, account);
        accountRepository.save(account);
        return accountMapper.toDto(account);
    }

    public PageResponse<AccountResponseDto> getAccounts(int page, int size){
        Page<Account> accountPage = accountRepository.findAll(PageRequest.of(page, size));
        PageResponse<AccountResponseDto> pageResponse = new PageResponse<>();


        pageResponse.setContents(
                accountPage.getContent().stream()
                        .map(accountMapper::toDto).toList()
        );
        pageResponse.setPage(accountPage.getNumber());
        pageResponse.setSize(accountPage.getSize());
        pageResponse.setTotalPages(accountPage.getTotalPages());
        pageResponse.setTotalElements(accountPage.getTotalElements());

        return pageResponse;
    }

    public Page<AccountResponseDto> searchAccounts(
            String name,
            Double minBalance,
            Pageable pageable) {

        Specification<Account> spec = Specification
                .where(AccountSpecification.hasName(name))
                .and(AccountSpecification.hasMinBalance(minBalance));

        Page<Account> accounts = accountRepository.findAll(spec, pageable);

        return accounts.map(accountMapper::toDto);
    }


    public void deleteAccount(Long id) {

        String role = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getAuthorities()
                .iterator()
                .next()
                .getAuthority();
        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();
        if (role.equals("ROLE_ADMIN")) {
            accountRepository.deleteById(id);
        }
        else {
            Account account = accountRepository
                    .findByIdAccountAndUserEmail(id, email)
                    .orElseThrow(() -> new RuntimeException("Not found or not yours"));

            accountRepository.delete(account);
        }

    }

    public List<AccountResponseDto> getAccountsForCurrentUser() {

        String role = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getAuthorities()
                .iterator()
                .next()
                .getAuthority();

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        List<Account> accounts;

        // 👑 ADMIN voit tout
        if (role.equals("ROLE_ADMIN")) {
            accounts = accountRepository.findAll();
        } else {
            // 👤 USER voit seulement ses comptes
            accounts = accountRepository.findByUserEmail(email);
        }

        return accounts.stream()
                .map(accountMapper::toDto)
                .toList();
    }


}
