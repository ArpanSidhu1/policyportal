package com.example.policyportal.Repository;

import com.example.policyportal.Models.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface paymentRepo extends JpaRepository<Payment, Long> {

}
