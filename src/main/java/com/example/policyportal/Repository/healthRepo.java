package com.example.policyportal.Repository;

import com.example.policyportal.Models.Health;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface healthRepo extends JpaRepository<Health, Long> {

    Optional<Health> findByCustomerId(Long customerId);
}
