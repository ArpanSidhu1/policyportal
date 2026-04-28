package com.example.policyportal.Service;

import com.example.policyportal.Enums.PolicyStatus;
import com.example.policyportal.Models.Customer;
import com.example.policyportal.Models.PolicySession;
import com.example.policyportal.Repository.custRepo;
import com.example.policyportal.Repository.policySessionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class PolicySessionService {

    @Autowired
    private policySessionRepo policySessionRepository;

    @Autowired
    private custRepo custRepo;

    public PolicySession save(PolicySession policySession) {
        return policySessionRepository.save(policySession);
    }

    public PolicySession createNewSession(Long customerId) {

        // Fetch customer from DB
        Customer customer = custRepo.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + customerId));

        // Build session
        PolicySession session = PolicySession.builder()
                .customer(customer)
                .policyStatus(PolicyStatus.CUSTOMER)
                .build();

        // Save and return
        return policySessionRepository.save(session);
    }

    public Optional<PolicySession> getById(Long id) {
        return policySessionRepository.findById(id);
    }

    public Optional<PolicySession> findByCustomerId(Long customerId) {
        return policySessionRepository.findByCustomerId(customerId);
    }

    public List<PolicySession> findByPolicyStatus(PolicyStatus policyStatus) {
        return policySessionRepository.findByPolicyStatus(policyStatus);
    }

    public List<PolicySession> findByCustomerIdOrderByCreatedAtDesc(Long customerId) {
        return policySessionRepository.findByCustomerIdOrderByCreatedAtDesc(customerId);
    }

    public List<PolicySession> getAll() {
        return policySessionRepository.findAll();
    }

    public void deleteById(Long id) {
        policySessionRepository.deleteById(id);
    }

    public void deleteByCustomerId(Long customerId) {
        policySessionRepository.deleteByCustomerId(customerId);
    }

    @Transactional
    public void updatePolicyStatus(Long customerId, PolicyStatus newStatus) {
        System.out.println("New Status Session  : "+newStatus);
        Optional<PolicySession> sessionOpt = policySessionRepository.findByCustomerId(customerId);
        System.out.println("Session Opt found: " + sessionOpt.isPresent());
        
        sessionOpt.ifPresent(session -> {
            System.out.println("Current status before update: " + session.getPolicyStatus());
            session.moveToStage(newStatus);
            PolicySession saved = policySessionRepository.save(session);
            System.out.println("Status after save: " + saved.getPolicyStatus());
            System.out.println("Saved session ID: " + saved.getId());
        });
    }

    public PolicySession advanceToNextStage(Long customerId) {
        Optional<PolicySession> sessionOpt = policySessionRepository.findByCustomerId(customerId);
        if (sessionOpt.isPresent()) {
            PolicySession session = sessionOpt.get();
            if (session.canAdvance()) {
                session.advanceToNextStage();
                return policySessionRepository.save(session);
            }
        }
        return null;
    }

    public long countByPolicyStatus(PolicyStatus policyStatus) {
        return policySessionRepository.findByPolicyStatus(policyStatus).size();
    }

    // Statistics methods
    public long getInProgressCount() {
        return PolicyStatus.values().length - 2; // Exclude COMPLETED and CANCELLED
    }

    public long getCompletedCount() {
        return countByPolicyStatus(PolicyStatus.COMPLETED);
    }

    public long getCancelledCount() {
        return countByPolicyStatus(PolicyStatus.CANCELLED);
    }

    public List<PolicySession> getActiveSessions() {
        return policySessionRepository.findAll().stream()
                .filter(session -> session.getPolicyStatus().isInProgress())
                .toList();
    }

    public PolicySession getOrCreateSession(Long customerId) {
        Optional<PolicySession> existingSession = findByCustomerId(customerId);
        return existingSession.orElse(createNewSession(customerId));
    }

    public String getPolicyStatus(Long customerId) {
        Optional<PolicySession> sessionOpt = findByCustomerId(customerId);
        return sessionOpt.map(session -> session.getPolicyStatus().name())
                        .orElse("NO_POLICY");
    }

}
