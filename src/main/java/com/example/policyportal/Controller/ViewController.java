package com.example.policyportal.Controller;

import com.example.policyportal.Enums.PolicyStatus;
import com.example.policyportal.Enums.Role;
import com.example.policyportal.Models.*;
import com.example.policyportal.Service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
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

    @Autowired
    private PolicySessionService policySessionService;

    @Autowired
    private UserService userService;

    @GetMapping({"/create-policy", "/create-policy/{id}"})
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'AGENT')")
    public String showCreatePolicyForm(
            @PathVariable(name = "id", required = false) Long pathId,
            @RequestParam(name = "id", required = false) Long queryId,
            @RequestParam(required = false) String mode,
            Model model) {

        // Use path parameter if available, otherwise use query parameter
        Long id = pathId != null ? pathId : queryId;

        if (id != null) {
            // Existing customer flow
            Customer customer = customerService.getById(id); // fetch from DB
            String policyStatus = policySessionService.getPolicyStatus(id);
            model.addAttribute("customer", customer);
            model.addAttribute("policyStatus",policyStatus);
        } else {
            // New customer flow
            System.out.println("Creating new customer form (no ID provided)");
            model.addAttribute("customer", new Customer());
        }

        boolean isView = "view".equalsIgnoreCase(mode);
        boolean isEdit = "edit".equalsIgnoreCase(mode);

        model.addAttribute("isView", isView);
        model.addAttribute("isEdit", isEdit);
        model.addAttribute("currentUser", userService.getCurrentUser());

        return "create-policy";
    }

    @GetMapping("/health/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'AGENT')")
    public String healthPage(@PathVariable Long id,
                             @RequestParam(required = false) String mode,
                             Model model) {

        Health health = healthService.findByCustomerId(id)
                .orElse(new Health());
        String policyStatus = policySessionService.getPolicyStatus(id);
        model.addAttribute("health", health);
        model.addAttribute("customerId", id);
        model.addAttribute("policyStatus",policyStatus);

        // flags
        boolean isView = "view".equalsIgnoreCase(mode);
        boolean isEdit = "edit".equalsIgnoreCase(mode);

        model.addAttribute("isView", isView);
        model.addAttribute("isEdit", isEdit);

        return "health";
    }

    @GetMapping("/kyc/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'AGENT')")
    public String kycPage(@PathVariable Long id,
                          @RequestParam(required = false) String mode,
                          Model model) {
        Kyc kyc = kycService.findByCustomerId(id)
                .orElse(new Kyc());
        String policyStatus = policySessionService.getPolicyStatus(id);

        model.addAttribute("kyc", kyc);
        model.addAttribute("customerId", id);


        // flags
        boolean isView = "view".equalsIgnoreCase(mode);
        boolean isEdit = "edit".equalsIgnoreCase(mode);

        model.addAttribute("policyStatus",policyStatus);
        model.addAttribute("isView", isView);
        model.addAttribute("isEdit", isEdit);

        return "kyc";
    }

    @GetMapping("/proposal/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'AGENT')")
    public String proposalPage(@PathVariable Long id,
                              @RequestParam(required = false) String mode,
                              Model model) {
        Proposal proposal = proposalService.findByCustomerId(id).orElse(new Proposal());
        String policyStatus = policySessionService.getPolicyStatus(id);
        model.addAttribute("proposal",proposal);
        model.addAttribute("customerId", id);

        // flags
        boolean isView = "view".equalsIgnoreCase(mode);
        boolean isEdit = "edit".equalsIgnoreCase(mode);

        model.addAttribute("policyStatus",policyStatus);
        model.addAttribute("isView", isView);
        model.addAttribute("isEdit", isEdit);

        return "proposal";
    }

    @GetMapping("/payment/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'AGENT')")
    public String paymentPage(@PathVariable Long id,
                              @RequestParam(required = false) String mode,
                              Model model) {
        Payment payment = paymentService.findByCustomerId(id).orElse(new Payment());
        String policyStatus = policySessionService.getPolicyStatus(id);
        model.addAttribute("payment", payment);
        model.addAttribute("customerId", id);

        // flags
        boolean isView = "view".equalsIgnoreCase(mode);
        boolean isEdit = "edit".equalsIgnoreCase(mode);

        model.addAttribute("isView", isView);
        model.addAttribute("policyStatus",policyStatus);
        model.addAttribute("isEdit", isEdit);

        return "payment";
    }

    @GetMapping("/policies")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'AGENT', 'USER')")
    public String policyListing(Model model) {
        List<Customer> customers = customerService.getAll();
        Role currentRole = userService.getCurrentUser().getRole();
        if(currentRole == Role.ROLE_MANAGER){
            customers = customers.stream()
                    .filter(c -> c.getPolicySession() != null &&
                            c.getPolicySession().getPolicyStatus() == PolicyStatus.VERIFIED
                           || c.getPolicySession().getPolicyStatus() == PolicyStatus.COMPLETED)
                    .toList();
        }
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
        model.addAttribute("currentUser", userService.getCurrentUser());

        System.out.println("Current Role of User  : "+userService.getCurrentUser().getRole());

        return "policies";
    }

}
