package com.example.policyportal.Service;

import com.example.policyportal.Models.Customer;
import com.example.policyportal.Repository.custRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    @Autowired
    private custRepo custRepo;

    public Customer save(Customer customer) {
        return custRepo.saveAndFlush(customer);
    }

    public Customer getById(Long id) {
        return custRepo.findById(id).orElse(null);
    }

    public List<Customer> getAll() {
        return custRepo.findAll();
    }

    public Boolean deletePolicy(Long id) {
        custRepo.deleteById(id);
        return true;
    }

}

