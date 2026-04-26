package com.project.smartbudget.entities;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_transaction;

    @Enumerated(EnumType.STRING)
    private TransactionType type_transaction;

    private Double amount;
    private LocalDate transaction_date;

    @ManyToOne
    private Category category;

    @ManyToOne
    private Account account;

    @ManyToOne
    private User user;
}
