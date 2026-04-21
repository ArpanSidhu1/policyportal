package com.example.policyportal.Repository;

import com.example.policyportal.Models.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface paymentRepo extends JpaRepository<Payment, Long> {
    Optional<Payment> findByCustomerId(Long customerId);
}
