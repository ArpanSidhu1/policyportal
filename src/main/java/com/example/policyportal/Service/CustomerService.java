package com.example.policyportal.Service;

import com.example.policyportal.Models.Customer;
import com.example.policyportal.Repository.custRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    @Autowired
    private custRepo custRepo;

    public boolean save(Customer customer) {
        if (customer.getId() != null) {
            System.out.println("It is Updating ");
            Optional<Customer> existingCustomer = custRepo.findById(customer.getId());
            if (existingCustomer.isPresent()) {
                Customer existing = existingCustomer.get();
                existing.setName(customer.getName());
                existing.setDob(customer.getDob());
                existing.setGender(customer.getGender());
                existing.setMobile(customer.getMobile());
                existing.setEmail(customer.getEmail());
                existing.setAddress(customer.getAddress());
                Customer saved = custRepo.save(existing);
                return false;
            } else {
                System.out.println("It is Creating ");
                customer.setId(null);
                Customer saved = custRepo.saveAndFlush(customer);
                return true;
            }
        } else {
            customer.setId(null);
            Customer saved = custRepo.saveAndFlush(customer);
            return true;
        }
    }

    public Customer getById(Long id) {
        System.out.println("DEBUG: CustomerService.getById called with ID: " + id);
        Customer customer = custRepo.findById(id).orElse(null);
        System.out.println("DEBUG: CustomerService.getById result: " + customer);
        System.out.println("DEBUG: CustomerService.getById result ID: " + (customer != null ? customer.getId() : "null"));
        return customer;
    }

    public List<Customer> getAll() {
        return custRepo.findAllWithPolicyStatus();
    }

    public Boolean deletePolicy(Long id) {
        custRepo.deleteById(id);
        return true;
    }

}

