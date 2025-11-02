package com.insurance.demo.service;

import com.insurance.demo.model.*;
import com.insurance.demo.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class CustomerService {
    
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private PolicyRepository policyRepository;
    
    public Page<Customer> getAllCustomers(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        return customerRepository.findAll(pageable);
    }
    
    public Optional<Customer> getCustomerById(Long id) {
        return customerRepository.findById(id);
    }
    
    public Customer createCustomer(Customer customer) {
        return customerRepository.save(customer);
    }
    
    public Customer updateCustomer(Long id, Customer customerDetails) {
        Optional<Customer> optionalCustomer = customerRepository.findById(id);
        if (optionalCustomer.isPresent()) {
            Customer customer = optionalCustomer.get();
            customer.setName(customerDetails.getName());
            customer.setEmail(customerDetails.getEmail());
            customer.setPhone(customerDetails.getPhone());
            return customerRepository.save(customer);
        }
        return null;
    }
    
    public boolean deleteCustomer(Long id) {
        if (customerRepository.existsById(id)) {
            customerRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    public Customer addPolicyToCustomer(Long customerId, Long policyId) {
        Optional<Customer> optionalCustomer = customerRepository.findById(customerId);
        Optional<Policy> optionalPolicy = policyRepository.findById(policyId);
        
        if (optionalCustomer.isPresent() && optionalPolicy.isPresent()) {
            Customer customer = optionalCustomer.get();
            Policy policy = optionalPolicy.get();
            customer.getPolicies().add(policy);
            return customerRepository.save(customer);
        }
        return null;
    }

    public Customer removePolicyFromCustomer(Long customerId, Long policyId) {
        Optional<Customer> optionalCustomer = customerRepository.findById(customerId);
        Optional<Policy> optionalPolicy = policyRepository.findById(policyId);
        
        if (optionalCustomer.isPresent() && optionalPolicy.isPresent()) {
            Customer customer = optionalCustomer.get();
            Policy policy = optionalPolicy.get();
            customer.getPolicies().remove(policy);
            return customerRepository.save(customer);
        }
        return null;
    }

    public Set<Policy> getCustomerPolicies(Long customerId) {
        Optional<Customer> customer = customerRepository.findById(customerId);
        return customer.map(Customer::getPolicies).orElse(null);
    }

}
