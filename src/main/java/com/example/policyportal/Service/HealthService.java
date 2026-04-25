package com.example.policyportal.Service;

import com.example.policyportal.Models.Health;
import com.example.policyportal.Repository.healthRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class HealthService {

    @Autowired
    private healthRepo healthRepo;

    public boolean save(Health health) {
        Optional<Health> existingHealth = healthRepo.findByCustomerId(health.getCustomerId());
        if (existingHealth.isPresent()) {
            Health existing = existingHealth.get();
            existing.setHeight(health.getHeight());
            existing.setWeight(health.getWeight());
            existing.setSmoking(health.getSmoking());
            existing.setDrinking(health.getDrinking());
            Health saved = healthRepo.save(existing);
            return false;
        } else {
            health.setId(null);
            Health saved = healthRepo.save(health);
            return true;
        }
    }

    public Health getById(Long id) {
        return healthRepo.findById(id).orElse(null);
    }

    public Optional<Health> findByCustomerId(Long customerId) {
        return healthRepo.findByCustomerId(customerId);
    }
}
