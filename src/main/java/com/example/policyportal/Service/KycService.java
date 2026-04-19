package com.example.policyportal.Service;

import com.example.policyportal.Models.Kyc;
import com.example.policyportal.Repository.kycRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class KycService {

    @Autowired
    private kycRepo kycRepo;

    public Kyc save(Kyc kyc) {
        return kycRepo.saveAndFlush(kyc);
    }

    public Kyc getById(Long id) {
        return kycRepo.findById(id).orElse(null);
    }
}
