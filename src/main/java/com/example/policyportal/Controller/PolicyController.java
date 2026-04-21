package com.example.policyportal.Controller;

import com.example.policyportal.Models.*;
import com.example.policyportal.Service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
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

    @RequestMapping("get-policy-list")
    public ResponseEntity<Map<Integer, String>> getPolicyList() {
        Map<Integer, String> map = new LinkedHashMap<>();
        map.put(1, "Abc Insurance");
        map.put(2, "Bcd Insurance");

        return ResponseEntity
                .status(HttpStatus.OK)
                .header("Custom-Header", "PolicyData")
                .body(map);
    }

    @PostMapping("/create-policy")
    public String saveCustomer(
            @ModelAttribute("customer") Customer customer,
            RedirectAttributes ra) {
        try {
            Customer saved = customerService.save(customer);
            policySessionService.createNewSession(saved.getId());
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
            logger.info("Saving health details for customer ID: {}", id);
            
            Health saved = healthService.save(health);
            logger.info("Health details saved successfully with ID: {}", saved.getId());
            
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
            Kyc saved = kycService.save(kyc);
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
            Proposal saved = proposalService.save(proposal);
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
            Payment saved = paymentService.save(payment);
            ra.addFlashAttribute("success", "Payment processed successfully!");
            return "redirect:/policies";
        } catch (Exception e) {
            logger.error("Failed to process payment: {}", e.getMessage(), e);
            ra.addFlashAttribute("error", "Failed to process payment: " + e.getMessage());
            return "redirect:/payment/" + id;
        }
    }

}
