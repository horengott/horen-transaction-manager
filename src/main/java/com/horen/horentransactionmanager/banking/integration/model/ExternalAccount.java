package com.horen.horentransactionmanager.banking.integration.model;

import com.horen.horentransactionmanager.account.enums.AccountType;

public record ExternalAccount(String ExternalAccountId, String iban, AccountType type, String currency) {
}
