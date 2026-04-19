package com.example.policyportal.Repository;

import com.example.policyportal.Models.Proposal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface proposalRepo extends JpaRepository<Proposal, Long> {

}
