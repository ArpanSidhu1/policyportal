package com.example.policyportal.Repository;

import com.example.policyportal.Enums.PolicyStatus;
import com.example.policyportal.Models.PolicySession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface policySessionRepo extends JpaRepository<PolicySession, Long> {
    
    Optional<PolicySession> findByCustomerId(Long customerId);
    
    List<PolicySession> findByPolicyStatus(PolicyStatus policyStatus);
    
    List<PolicySession> findByCustomerIdOrderByCreatedAtDesc(Long customerId);
    
    void deleteByCustomerId(Long customerId);
    
    // Custom queries for statistics
    long countByPolicyStatus(PolicyStatus policyStatus);
    
    List<PolicySession> findByPolicyStatusIn(List<PolicyStatus> statuses);
    
}
