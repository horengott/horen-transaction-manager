package com.horen.horentransactionmanager.account.entity;

import com.horen.horentransactionmanager.banking.entity.BankConnection;
import com.horen.horentransactionmanager.account.enums.AccountType;

import jakarta.persistence.*;
import java.util.UUID;
import java.time.Instant;

@Entity
@Table(
        name = "accounts",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {
                                "connection_id",
                                "external_account_id"
                        }
                )
        }
)
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "connection_id")
    private BankConnection connection;

    @Column(name = "external_account_id")
    private String externalAccountId;

    @Column(length = 34)
    private String iban;

    @Column(length = 3)
    private String currency;

    @Enumerated(EnumType.STRING)
    @Column()
    private AccountType type;

    @Column(updatable = false)
    private Instant createdAt;

    protected Account() {
    }

    public Account(BankConnection connection, String externalAccountId, String iban, String currency, AccountType type) {
        this.connection = connection;
        this.externalAccountId = externalAccountId;
        this.iban = iban;
        this.currency = currency;
        this.type = type;
        this.createdAt = Instant.now();
    }
}