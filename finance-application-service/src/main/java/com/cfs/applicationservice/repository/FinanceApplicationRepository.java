package com.cfs.applicationservice.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cfs.applicationservice.entity.ApplicationStatus;
import com.cfs.applicationservice.entity.FinanceApplication;

public interface FinanceApplicationRepository
        extends JpaRepository<FinanceApplication, Long> {

    Optional<FinanceApplication> findByApplicationNumber(
            String applicationNumber
    );

    List<FinanceApplication> findByCustomerId(
            Long customerId
    );

    // Credit Assessment Queue
    List<FinanceApplication> findByStatus(
            ApplicationStatus status
    );
}