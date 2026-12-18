package com.horen.horentransactionmanager.banking.integration.model;

import java.util.UUID;

import com.horen.horentransactionmanager.banking.enums.Bank;
import com.horen.horentransactionmanager.banking.enums.Provider;

public record AccountAccess(UUID userId, UUID connId, Bank bank, Provider provider, String ExternalConsentId) {
}
