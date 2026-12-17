package com.horen.horentransactionmanager.account.repository;

import com.horen.horentransactionmanager.account.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AccountRepository extends JpaRepository<Account, UUID> {

    List<Account> findAllByConnection_Id(UUID connectionId);

    Optional<Account> findByConnection_IdAndExternalAccountId(UUID connectionId, String externalAccountId);
}