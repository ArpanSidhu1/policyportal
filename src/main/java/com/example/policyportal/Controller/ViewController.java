package com.example.policyportal.Controller;

import com.example.policyportal.Models.*;
import com.example.policyportal.Service.CustomerService;
import com.example.policyportal.Service.HealthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ViewController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private HealthService healthService;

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
        model.addAttribute("kyc", new Kyc());
        model.addAttribute("customerId", id);
        System.out.println("Model Information  : "+model);
        return "kyc";
    }

    @GetMapping("/proposal/{id}")
    public String proposalPage(@PathVariable Long id, Model model) {
        model.addAttribute("proposal", new Proposal());
        model.addAttribute("customerId", id);
        return "proposal";
    }

    @GetMapping("/payment/{id}")
    public String paymentPage(@PathVariable Long id, Model model) {
        model.addAttribute("payment", new Payment());
        model.addAttribute("customerId", id);
        return "payment";
    }

}
