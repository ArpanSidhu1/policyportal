package com.example.policyportal.Models;

import com.example.policyportal.Enums.PolicyStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "policy_session")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PolicySession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @Column(name = "policy_status", nullable = false)
    @Enumerated(EnumType.STRING)
    private PolicyStatus policyStatus;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    public void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        // Default to CUSTOMER stage when creating new session
        if (this.policyStatus == null) {
            this.policyStatus = PolicyStatus.CUSTOMER;
        }
    }

    @PreUpdate
    public void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    public void advanceToNextStage() {
        this.policyStatus = PolicyStatus.getNextStage(this.policyStatus);
    }

    public void moveToStage(PolicyStatus newStage) {
        System.out.println("New Stage is this : "+newStage);
        this.policyStatus = newStage;
    }

    public boolean canAdvance() {
        return this.policyStatus.isInProgress() && this.policyStatus != PolicyStatus.PAYMENT;
    }

    public boolean isCompleted() {
        return this.policyStatus.isCompleted();
    }

    public boolean isCancelled() {
        return this.policyStatus.isCancelled();
    }

}
