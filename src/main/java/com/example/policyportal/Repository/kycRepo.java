package com.example.policyportal.Repository;

import com.example.policyportal.Models.Kyc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface kycRepo extends JpaRepository<Kyc, Long> {
    Optional<Kyc> findByCustomerId(Long customerId);
}
