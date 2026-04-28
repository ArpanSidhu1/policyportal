package com.example.policyportal.Repository;

import com.example.policyportal.Models.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface custRepo extends JpaRepository<Customer,Long> {

    @Query("SELECT DISTINCT c FROM Customer c LEFT JOIN FETCH c.policySession ORDER BY c.createdAt DESC")
    List<Customer> findAllWithPolicyStatus();
    
    @Query("SELECT c, ps.policyStatus, ps.id " +
           "FROM Customer c " +
           "LEFT JOIN PolicySession ps ON c.id = ps.customer.id " +
           "WHERE c.id = :customerId")
    Object[] findWithPolicyStatusById(@Param("customerId") Long customerId);
}
