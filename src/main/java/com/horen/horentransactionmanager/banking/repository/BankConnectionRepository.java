package com.horen.horentransactionmanager.banking.repository;

import com.horen.horentransactionmanager.banking.entity.BankConnection;
import com.horen.horentransactionmanager.banking.enums.Bank;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface BankConnectionRepository extends JpaRepository<BankConnection, UUID> {

    List<BankConnection> findAllByUser_Id(UUID userId);

    List<BankConnection> findAllByUser_IdAndBank(UUID userId, Bank bank);
}