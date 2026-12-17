package com.horen.horentransactionmanager.transaction.entity;

import com.horen.horentransactionmanager.account.entity.Account;
import com.horen.horentransactionmanager.transaction.enums.*;

import jakarta.persistence.*;
import java.util.UUID;
import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

@Entity
@Table(name="transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id")
    private Account account;
    private String externalTransactionId;

    @Column(precision = 19, scale = 4, nullable = false)
    private BigDecimal amount;

    @Column(length = 3, nullable = false)
    private String currency;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionDirection direction;

    @Enumerated(EnumType.STRING)
    @Column()
    private TransactionStatus status;

    private String creditorName;
    private String debtorName;
    private String remitanceInfo;
    private String transactionCode;

    private LocalDate bookedDate;
    private LocalDate valueDate;

    @Column(updatable = false)
    private Instant fetchedAt;

    protected Transaction() {}

    public Transaction( String externalTransactionId, Account account, BigDecimal amount, String currency, TransactionDirection direction, TransactionStatus status, Instant fetchedAt) {
        this.externalTransactionId = externalTransactionId;
        this.account = account;
        this.amount = amount;
        this.currency = currency;
        this.direction = direction;
        this.status = status;
        this.fetchedAt = Instant.now();
    }
}
