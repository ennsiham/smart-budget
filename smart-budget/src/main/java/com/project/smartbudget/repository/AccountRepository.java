package com.project.smartbudget.repository;

import com.project.smartbudget.dto.AccountDto;
import com.project.smartbudget.entities.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface AccountRepository extends JpaRepository<Account, Long>, JpaSpecificationExecutor<Account> {
    List<AccountDto> findByUserEmail(String email);
}
