package com.horen.horentransactionmanager.account.entity;

import com.horen.horentransactionmanager.account.enums.BalanceType;

import jakarta.persistence.*;
import java.util.UUID;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "balance_snapshots")
public class BalanceSnapshot {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "account_id")
    private Account account;

    @Column(precision = 19, scale = 4)
    private BigDecimal amount;

    @Column(length = 3)
    private String currency;

    @Enumerated(EnumType.STRING)
    @Column()
    private BalanceType type;

    @Column(updatable = false)
    private Instant fetchedAt;

    protected BalanceSnapshot() {
    }

    public BalanceSnapshot(Account account, BigDecimal amount, String currency, BalanceType type) {
        this.account = account;
        this.amount = amount;
        this.currency = currency;
        this.type = type;
        this.fetchedAt = Instant.now();
    }
}