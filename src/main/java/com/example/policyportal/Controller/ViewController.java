package com.example.policyportal.Controller;

import com.example.policyportal.Models.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

    @GetMapping("/create-policy")
    public String showCreatePolicyForm(Model model) {
        model.addAttribute("customer", new Customer());
        return "create-policy";           // → templates/create-policy.html
    }

    @GetMapping("/health")
    public String showHealth(Model model) {
        model.addAttribute("health", new Health());
        return "health";
    }

    @GetMapping("/kyc")
    public String showKyc(Model model) {
        model.addAttribute("kyc", new Kyc());
        return "kyc";
    }

    @GetMapping("/proposal")
    public String showProposal(Model model) {
        model.addAttribute("proposal", new Proposal());
        return "proposal";
    }

    @GetMapping("/payment")
    public String showPayment(Model model) {
        model.addAttribute("payment", new Payment());
        return "payment";
    }

}
