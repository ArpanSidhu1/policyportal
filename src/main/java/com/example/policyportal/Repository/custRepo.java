package com.example.policyportal.Repository;

import com.example.policyportal.Models.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface custRepo extends JpaRepository<Customer,Long> {

}
