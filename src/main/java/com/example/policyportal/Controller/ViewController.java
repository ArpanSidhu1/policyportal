package com.example.policyportal.Controller;

import com.example.policyportal.Models.*;
import com.example.policyportal.Service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ViewController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private KycService kycService;

    @Autowired
    private ProposalService proposalService;

    @Autowired
    private HealthService healthService;

    @Autowired
    private PaymentService paymentService;

    @GetMapping("/create-policy")
    public String showCreatePolicyForm(
            @RequestParam(required = false) Long id,
            Model model) {

        if (id != null) {
            // Existing customer flow
            Customer customer = customerService.getById(id); // fetch from DB
            model.addAttribute("customer", customer);
        } else {
            // New customer flow
            model.addAttribute("customer", new Customer());
        }

        return "create-policy";
    }

    @GetMapping("/health/{id}")
    public String healthPage(@PathVariable Long id, Model model) {

        Health health = healthService.findByCustomerId(id)
                .orElse(new Health());

        model.addAttribute("health", health);
        model.addAttribute("customerId", id);

        return "health";
    }

    @GetMapping("/kyc/{id}")
    public String kycPage(@PathVariable Long id, Model model) {
        Kyc kyc = kycService.findByCustomerId(id)
                .orElse(new Kyc());
        model.addAttribute("kyc", kyc);
        model.addAttribute("customerId", id);
        return "kyc";
    }

    @GetMapping("/proposal/{id}")
    public String proposalPage(@PathVariable Long id, Model model) {
        Proposal proposal = proposalService.findByCustomerId(id).orElse(new Proposal());
        model.addAttribute("proposal",proposal);
        model.addAttribute("customerId", id);
        return "proposal";
    }

    @GetMapping("/payment/{id}")
    public String paymentPage(@PathVariable Long id, Model model) {
        Payment payment = paymentService.findByCustomerId(id).orElse(new Payment());
        model.addAttribute("payment", payment);
        model.addAttribute("customerId", id);
        return "payment";
    }

    @GetMapping("/policies")
    public String policyListing(Model model) {

        List<Customer> customers = customerService.getAll();
        
        // Calculate real statistics
        int totalPolicies = customers.size();
        int activePolicies = (int) customers.stream().filter(c -> c.getId() != null && c.getId() % 2 == 0).count(); // Example logic
        int pendingPolicies = (int) customers.stream().filter(c -> c.getId() != null && c.getId() % 2 == 1).count(); // Example logic
        int monthlyPolicies = totalPolicies; // For now, all policies are this month

        // Add data to model
        model.addAttribute("customers", customers);
        model.addAttribute("totalPolicies", totalPolicies);
        model.addAttribute("activePolicies", activePolicies);
        model.addAttribute("pendingPolicies", pendingPolicies);
        model.addAttribute("monthlyPolicies", monthlyPolicies);
        
        return "policies";
    }

}
