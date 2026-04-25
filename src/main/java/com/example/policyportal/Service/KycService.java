package com.example.policyportal.Service;

import com.example.policyportal.Models.Kyc;
import com.example.policyportal.Repository.kycRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class KycService {

    @Autowired
    private kycRepo kycRepo;

    public boolean save(Kyc kyc) {

        // Check if KYC record already exists for this customer
        Optional<Kyc> existingKyc = kycRepo.findByCustomerId(kyc.getCustomerId());
        if (existingKyc.isPresent()) {
            // Update existing record
            Kyc existing = existingKyc.get();
            existing.setDocType(kyc.getDocType());
            existing.setDocNo(kyc.getDocNo());
            Kyc saved = kycRepo.save(existing);
            return false;
        } else {
            kyc.setId(null);
            Kyc saved = kycRepo.save(kyc);
            return true;
        }
    }

    public Kyc getById(Long id) {
        return kycRepo.findById(id).orElse(null);
    }

    public Optional<Kyc> findByCustomerId(Long customerId) {
        return kycRepo.findByCustomerId(customerId);
    }
}
