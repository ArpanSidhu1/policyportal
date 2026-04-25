package com.example.policyportal.Service;

import com.example.policyportal.Models.Payment;
import com.example.policyportal.Repository.paymentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PaymentService {

    @Autowired
    private paymentRepo paymentRepo;

    public Boolean save(Payment payment) {
        Optional<Payment> existingPayment = paymentRepo.findByCustomerId(payment.getCustomerId());
        if (existingPayment.isPresent()) {
            Payment existing = existingPayment.get();
            existing.setPaymentMode(payment.getPaymentMode());
            existing.setTransactionId(payment.getTransactionId());
            existing.setPaymentStatus(payment.getPaymentStatus());
            existing.setPaidAt(payment.getPaidAt());
            return false;
        } else {
            payment.setId(null);
           return true;
        }
    }

    public Payment getById(Long id) {
        return paymentRepo.findById(id).orElse(null);
    }

    public Optional<Payment> findByCustomerId(Long customerId) {
        return paymentRepo.findByCustomerId(customerId);
    }
}
