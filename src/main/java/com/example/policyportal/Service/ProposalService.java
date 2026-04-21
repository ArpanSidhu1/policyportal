package com.example.policyportal.Service;

import com.example.policyportal.Models.Proposal;
import com.example.policyportal.Repository.proposalRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.OptionalLong;

@Service
public class ProposalService {

    @Autowired
    private proposalRepo proposalRepo;

    public Proposal save(Proposal proposal) {
        // Check if proposal record already exists for this customer
        Optional<Proposal> existingProposal = proposalRepo.findByCustomerId(proposal.getCustomerId());
        if (existingProposal.isPresent()) {
            // Update existing record
            Proposal existing = existingProposal.get();
            existing.setNomineeName(proposal.getNomineeName());
            existing.setRelation(proposal.getRelation());
            existing.setPolicyType(proposal.getPolicyType());
            existing.setCoverageAmount(proposal.getCoverageAmount());
            existing.setTenure(proposal.getTenure());
            existing.setStatus(proposal.getStatus());
            Proposal saved = proposalRepo.save(existing);
            return saved;
        } else {
            // Ensure ID is null for new record to let database auto-generate
            proposal.setId(null);
            Proposal saved = proposalRepo.save(proposal);
            return saved;
        }
    }

    public Proposal getById(Long id) {
        return proposalRepo.findById(id).orElse(null);
    }

    public Optional<Proposal> findByCustomerId(Long id) {
        return proposalRepo.findByCustomerId(id);
    }
}
