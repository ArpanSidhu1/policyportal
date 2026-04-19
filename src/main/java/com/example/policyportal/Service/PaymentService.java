package com.example.policyportal.Service;

import com.example.policyportal.Models.Payment;
import com.example.policyportal.Repository.paymentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    @Autowired
    private paymentRepo paymentRepo;

    public Payment save(Payment payment) {
        return paymentRepo.saveAndFlush(payment);
    }

    public Payment getById(Long id) {
        return paymentRepo.findById(id).orElse(null);
    }
}
