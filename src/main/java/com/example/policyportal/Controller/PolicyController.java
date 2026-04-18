package com.example.policyportal.Controller;

import com.example.policyportal.Models.Customer;
import com.example.policyportal.Service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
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
            ra.addFlashAttribute("success", "Customer saved successfully!");
            return "redirect:/health/" + saved.getId();
        } catch (Exception e) {
            logger.error("Failed to save customer: {}", e.getMessage(), e);
            ra.addFlashAttribute("error", "Failed to save customer: " + e.getMessage());
            return "redirect:/create-policy";
        }
    }

}
