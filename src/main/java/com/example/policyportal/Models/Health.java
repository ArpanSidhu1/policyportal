package com.example.policyportal.Models;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "health")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Health {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "customer_id", nullable = false)
    private Long customerId;

    @Column(name = "smoking", nullable = false)
    private Boolean smoking;

    @Column(name = "drinking", nullable = false)
    private Boolean drinking;

    @Column(name = "height", nullable = false)
    private Double height;      // in cm

    @Column(name = "weight", nullable = false)
    private Double weight;      // in kg

    @Column(name = "bmi")
    private Double bmi;         // auto-calculated: weight / (height/100)^2

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    @PreUpdate
    public void calculateBMI() {
        if (height != null && weight != null && height > 0) {
            double heightInMeters = height / 100.0;
            this.bmi = Math.round((weight / (heightInMeters * heightInMeters)) * 100.0) / 100.0;
        }
    }
}