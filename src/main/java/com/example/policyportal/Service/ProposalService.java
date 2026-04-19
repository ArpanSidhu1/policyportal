package com.example.policyportal.Service;

import com.example.policyportal.Models.Proposal;
import com.example.policyportal.Repository.proposalRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProposalService {

    @Autowired
    private proposalRepo proposalRepo;

    public Proposal save(Proposal proposal) {
        return proposalRepo.saveAndFlush(proposal);
    }

    public Proposal getById(Long id) {
        return proposalRepo.findById(id).orElse(null);
    }
}
