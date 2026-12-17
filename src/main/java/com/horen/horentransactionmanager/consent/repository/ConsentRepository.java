package com.horen.horentransactionmanager.consent.repository;

import com.horen.horentransactionmanager.consent.entity.Consent;
import com.horen.horentransactionmanager.consent.enums.ConsentStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ConsentRepository extends JpaRepository<Consent, UUID> {

    List<Consent> findAllByConnection_Id(UUID connectionId);

    List<Consent> findAllByConnection_IdAndStatus(UUID connectionId, ConsentStatus status);
}