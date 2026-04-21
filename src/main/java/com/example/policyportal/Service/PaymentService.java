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

    public Payment save(Payment payment) {
        // Check if payment record already exists for this customer
        Optional<Payment> existingPayment = paymentRepo.findByCustomerId(payment.getCustomerId());
        if (existingPayment.isPresent()) {
            // Update existing record
            Payment existing = existingPayment.get();
            existing.setPaymentMode(payment.getPaymentMode());
            existing.setTransactionId(payment.getTransactionId());
            existing.setPaymentStatus(payment.getPaymentStatus());
            existing.setPaidAt(payment.getPaidAt());
            return paymentRepo.save(existing);
        } else {
            payment.setId(null);
            return paymentRepo.save(payment);
        }
    }

    public Payment getById(Long id) {
        return paymentRepo.findById(id).orElse(null);
    }

    public Optional<Payment> findByCustomerId(Long customerId) {
        return paymentRepo.findByCustomerId(customerId);
    }
}
