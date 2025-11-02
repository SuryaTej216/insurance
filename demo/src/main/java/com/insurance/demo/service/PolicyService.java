package com.insurance.demo.service;

import com.insurance.demo.model.*;
import com.insurance.demo.repository.PolicyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class PolicyService {
    
    @Autowired
    private PolicyRepository policyRepository;
    
    public Page<Policy> getAllPolicies(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return policyRepository.findAll(pageable);
    }
    
    public Optional<Policy> getPolicyById(Long id) {
        return policyRepository.findById(id);
    }
    
    public Policy createPolicy(Policy policy) {
        return policyRepository.save(policy);
    }
    
    public Policy updatePolicy(Long id, Policy policyDetails) {
        Optional<Policy> optionalPolicy = policyRepository.findById(id);
        if (optionalPolicy.isPresent()) {
            Policy policy = optionalPolicy.get();
            policy.setPolicyNumber(policyDetails.getPolicyNumber());
            policy.setType(policyDetails.getType());
            policy.setPremium(policyDetails.getPremium());
            policy.setCoverageAmount(policyDetails.getCoverageAmount());
            return policyRepository.save(policy);
        }
        return null;
    }
    
    public boolean deletePolicy(Long id) {
        if (policyRepository.existsById(id)) {
            policyRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    public Set<Customer> getPolicyCustomers(Long policyId) {
        Optional<Policy> policy = policyRepository.findById(policyId);
        return policy.map(Policy::getCustomers).orElse(null);
    }

}
