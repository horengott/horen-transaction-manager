package com.horen.horentransactionmanager.transaction.repository;

import com.horen.horentransactionmanager.transaction.entity.Transaction;
import com.horen.horentransactionmanager.transaction.enums.TransactionStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface TransactionRepository extends JpaRepository<Transaction, UUID> {

    List<Transaction> findAllByAccount_Id(UUID accountId);

    List<Transaction> findAllByAccount_IdAndStatus(UUID accountId, TransactionStatus status);

    List<Transaction> findAllByAccount_IdAndExternalTransactionId(UUID accountId, String externalTransactionId);
}