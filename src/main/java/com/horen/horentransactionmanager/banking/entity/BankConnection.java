package com.horen.horentransactionmanager.banking.entity;

import com.horen.horentransactionmanager.user.entity.User;
import com.horen.horentransactionmanager.banking.enums.*;

import jakarta.persistence.*;
import java.util.UUID;
import java.time.Instant;

@Entity
@Table(name = "bank_connections")
public class BankConnection {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @Enumerated(EnumType.STRING)
    @Column()
    private Bank bank;

    @Enumerated(EnumType.STRING)
    @Column()
    private Provider provider;

    @Enumerated(EnumType.STRING)
    @Column()
    private BankConnectionStatus status;

    @Column(updatable = false)
    private Instant createdAt;

    protected BankConnection() {
    }

    public BankConnection(User user, Bank bank, Provider provider) {
        this.user = user;
        this.bank = bank;
        this.provider = provider;
        this.status = BankConnectionStatus.PENDING;
        this.createdAt = Instant.now();
    }
}