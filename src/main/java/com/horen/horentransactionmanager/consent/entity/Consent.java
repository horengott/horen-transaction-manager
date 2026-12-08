package com.horen.horentransactionmanager.consent.entity;

import com.horen.horentransactionmanager.banking.entity.BankConnection;
import com.horen.horentransactionmanager.consent.enums.*;

import jakarta.persistence.*;
import java.util.UUID;
import java.util.Set;
import java.util.HashSet;
import java.time.Instant;

@Entity
@Table(name = "consents")
public class Consent {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "connection_id")
    private BankConnection connection;

    private String externalConsentId;

    @Enumerated(EnumType.STRING)
    @Column()
    private ConsentStatus status;

    @ElementCollection
    @CollectionTable(name = "consent_scopes", joinColumns = @JoinColumn(name = "consent_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "scope")
    private Set<ConsentScope> scopes = new HashSet<>();

    @Column(updatable = false)
    private Instant createdAt;

    private Instant expiresAt;

    protected Consent() {
    }

    public Consent(BankConnection connection, Set<ConsentScope> scopes) {
        this.connection = connection;
        this.scopes = new HashSet<>(scopes);
        this.status = ConsentStatus.PENDING;
        this.createdAt = Instant.now();
    }
}