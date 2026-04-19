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

    public Health save(Health health) {
        System.out.println("DEBUG: Health entity before save - ID: " + health.getId() + ", CustomerID: " + health.getCustomerId());
        
        // Check if health record already exists for this customer
        Optional<Health> existingHealth = healthRepo.findByCustomerId(health.getCustomerId());
        if (existingHealth.isPresent()) {
            // Update existing record
            Health existing = existingHealth.get();
            System.out.println("DEBUG: Updating existing health record - ID: " + existing.getId());
            existing.setHeight(health.getHeight());
            existing.setWeight(health.getWeight());
            existing.setSmoking(health.getSmoking());
            existing.setDrinking(health.getDrinking());
            Health saved = healthRepo.save(existing);
            System.out.println("DEBUG: Health entity after update - ID: " + saved.getId());
            return saved;
        } else {
            System.out.println("DEBUG: Creating new health record - ID: " + health.getId());
            // Ensure ID is null for new record to let database auto-generate
            health.setId(null);
            Health saved = healthRepo.save(health);
            System.out.println("DEBUG: Health entity after create - ID: " + saved.getId());
            return saved;
        }
    }

    public Health getById(Long id) {
        return healthRepo.findById(id).orElse(null);
    }

    public Optional<Health> findByCustomerId(Long customerId) {
        return healthRepo.findByCustomerId(customerId);
    }
}
