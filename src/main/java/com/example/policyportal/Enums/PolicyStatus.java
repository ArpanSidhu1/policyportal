package com.example.policyportal.Enums;

public enum PolicyStatus {
    CUSTOMER("Customer"),
    HEALTH("Health"),
    KYC("KYC"),
    PROPOSAL("Proposal"),
    PAYMENT("Payment"),
    COMPLETED("Completed"),
    CANCELLED("Cancelled"),
    VERIFIED("Verified");

    private final String displayName;

    PolicyStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static PolicyStatus fromDisplayName(String displayName) {
        for (PolicyStatus status : PolicyStatus.values()) {
            if (status.displayName.equals(displayName)) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown display name: " + displayName);
    }

    public static PolicyStatus getNextStage(PolicyStatus currentStage) {
        switch (currentStage) {
            case CUSTOMER:
                return HEALTH;
            case HEALTH:
                return KYC;
            case KYC:
                return PROPOSAL;
            case PROPOSAL:
                return PAYMENT;
            case PAYMENT:
                return COMPLETED;
            case VERIFIED:
                return VERIFIED;
            default:
                return currentStage;
        }
    }

    public static PolicyStatus getPreviousStage(PolicyStatus currentStage) {
        switch (currentStage) {
            case HEALTH:
                return CUSTOMER;
            case KYC:
                return HEALTH;
            case PROPOSAL:
                return KYC;
            case PAYMENT:
                return PROPOSAL;
            case COMPLETED:
                return PAYMENT;
            case VERIFIED:
                return VERIFIED;
            default:
                return currentStage;
        }
    }

    public boolean isCompleted() {
        return this == COMPLETED;
    }

    public boolean isCancelled() {
        return this == CANCELLED;
    }

    public boolean isInProgress() {
        return this != COMPLETED && this != CANCELLED;
    }
}
