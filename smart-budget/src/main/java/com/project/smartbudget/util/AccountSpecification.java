package com.project.smartbudget.util;

import com.project.smartbudget.entities.Account;
import org.springframework.data.jpa.domain.Specification;

public class AccountSpecification {

    public static Specification<Account> hasName(String name) {
        return (root, query, cb) ->
                name == null ? null : cb.equal(root.get("name"), name);
    }

    public static Specification<Account> hasMinBalance(Double balance) {
        return (root, query, cb) ->
                balance == null ? null : cb.greaterThanOrEqualTo(root.get("balance"), balance);
    }
}