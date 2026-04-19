package com.example.policyportal.Repository;

import com.example.policyportal.Models.Kyc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface kycRepo extends JpaRepository<Kyc, Long> {

}
