package com.example.policyportal.Controller;

import com.example.policyportal.Enums.PolicyStatus;
import com.example.policyportal.Models.*;
import com.example.policyportal.Service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;

@Controller
public class PolicyController {

    private static final Logger logger = LoggerFactory.getLogger(PolicyController.class);

    @Autowired
    private CustomerService customerService;

    @Autowired
    private HealthService healthService;

    @Autowired
    private KycService kycService;

    @Autowired
    private ProposalService proposalService;

    @Autowired
    private PaymentService paymentService;

    @Autowired
    private PolicySessionService policySessionService;

    @PostMapping("/create-policy")
    public String saveCustomer(
            @ModelAttribute("customer") Customer customer,
            RedirectAttributes ra) {
        try {
            boolean isNewRecord = customerService.save(customer);
            Customer saved = customerService.getById(customer.getId());
            if (isNewRecord) {
                policySessionService.createNewSession(saved.getId());
            }
            ra.addFlashAttribute("success", "Customer saved successfully!");
            return "redirect:/health/" + saved.getId();
        } catch (Exception e) {
            logger.error("Failed to save customer: {}", e.getMessage(), e);
            ra.addFlashAttribute("error", "Failed to save customer: " + e.getMessage());
            return "redirect:/create-policy";
        }
    }

    @PostMapping("/health/{id}")
    public String saveHealth(
            @PathVariable Long id,
            @ModelAttribute("health") Health health,
            RedirectAttributes ra) {

        try {
            health.setCustomerId(id);
            boolean isNewRecord = healthService.save(health);
            System.out.println("Is New Record : " +isNewRecord);
            if (isNewRecord) {
                System.out.println("Updating Policy Status");
                policySessionService.updatePolicyStatus(id, PolicyStatus.HEALTH);
            }
            
            ra.addFlashAttribute("success", "Health details saved successfully!");
            return "redirect:/kyc/" + id;

        } catch (Exception e) {
            logger.error("Failed to save health details for customer ID {}: {}", id, e.getMessage(), e);
            ra.addFlashAttribute("error", "Failed to save health details: " + e.getMessage());
            return "redirect:/health/" + id;
        }
    }

    @PostMapping("/kyc/{id}")
    public String saveKyc(
            @PathVariable Long id,
            @ModelAttribute("kyc") Kyc kyc,
            RedirectAttributes ra) {
        try {
            kyc.setCustomerId(id);
            boolean isNewRecord = kycService.save(kyc);
            if (isNewRecord) {
                policySessionService.updatePolicyStatus(id, PolicyStatus.KYC);
            }
            ra.addFlashAttribute("success", "KYC details saved successfully!");
            return "redirect:/proposal/" + id;
        } catch (Exception e) {
            logger.error("Failed to save KYC details: {}", e.getMessage(), e);
            ra.addFlashAttribute("error", "Failed to save KYC details: " + e.getMessage());
            return "redirect:/kyc/" + id;
        }
    }

    @PostMapping("/proposal/{id}")
    public String saveProposal(
            @PathVariable Long id,
            @ModelAttribute("proposal") Proposal proposal,
            RedirectAttributes ra) {
        try {
            proposal.setCustomerId(id);
            boolean isNewRecord = proposalService.save(proposal);
            if (isNewRecord) {
                policySessionService.updatePolicyStatus(id, PolicyStatus.PROPOSAL);
            }
            ra.addFlashAttribute("success", "Proposal details saved successfully!");
            return "redirect:/payment/" + id;
        } catch (Exception e) {
            logger.error("Failed to save proposal details: {}", e.getMessage(), e);
            ra.addFlashAttribute("error", "Failed to save proposal details: " + e.getMessage());
            return "redirect:/proposal/" + id;
        }
    }

    @PostMapping("/payment/{id}")
    public String savePayment(
            @PathVariable Long id,
            @ModelAttribute("payment") Payment payment,
            RedirectAttributes ra) {
        try {
            payment.setCustomerId(id);
            boolean isNewRecord = paymentService.save(payment);
            
            // Only update policy status if it's a new record
            if (isNewRecord) {
                policySessionService.updatePolicyStatus(id, PolicyStatus.COMPLETED);
            }
            
            ra.addFlashAttribute("success", "Payment processed successfully!");
            return "redirect:/policies";
        } catch (Exception e) {
            logger.error("Failed to process payment: {}", e.getMessage(), e);
            ra.addFlashAttribute("error", "Failed to process payment: " + e.getMessage());
            return "redirect:/payment/" + id;
        }
    }

    @GetMapping("/delete-policy/{id}")
    public String deletePolicy(@PathVariable Long id,
                               RedirectAttributes redirectAttributes) {
        try {
            Boolean deleted = customerService.deletePolicy(id);

            if (deleted) {
                redirectAttributes.addFlashAttribute("successMessage", "Policy deleted successfully!");
            } else {
                redirectAttributes.addFlashAttribute("errorMessage", "Failed to delete policy.");
            }

        } catch (Exception e) {
            logger.error("Delete failed: {}", e.getMessage(), e);
            redirectAttributes.addFlashAttribute("errorMessage", "Something went wrong!");
        }

        return "redirect:/policies";
    }

    @GetMapping("/verify-policy/{id}")
    public String verifyPolicy(@PathVariable Long id, RedirectAttributes ra) {
        try {
            System.out.println("It is showing as verified");
            policySessionService.updatePolicyStatus(id, PolicyStatus.VERIFIED);
            ra.addFlashAttribute("successMessage", "Policy verified successfully!");
            return "redirect:/policies";
        } catch (Exception e) {
            logger.error("Verify failed: {}", e.getMessage(), e);
            ra.addFlashAttribute("errorMessage", "Something went wrong!");
            return "redirect:/policies";
        }
    }

}
