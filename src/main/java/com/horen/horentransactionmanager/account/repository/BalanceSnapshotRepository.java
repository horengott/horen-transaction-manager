package com.horen.horentransactionmanager.account.repository;

import com.horen.horentransactionmanager.account.entity.BalanceSnapshot;
import com.horen.horentransactionmanager.account.enums.BalanceType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BalanceSnapshotRepository extends JpaRepository<BalanceSnapshot, UUID> {

    List<BalanceSnapshot> findAllByAccount_IdOrderByFetchedAtDesc(UUID accountId);

    Optional<BalanceSnapshot>
    findFirstByAccount_IdAndTypeOrderByFetchedAtDesc(UUID accountId, BalanceType type);
}