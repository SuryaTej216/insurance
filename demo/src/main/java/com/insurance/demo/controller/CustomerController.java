package com.insurance.demo.controller;

import com.insurance.demo.model.*;
import com.insurance.demo.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    
    @Autowired
    private CustomerService customerService;
    
    @GetMapping
    public Page<Customer> getAllCustomersPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return customerService.getAllCustomers(page, size);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Long id) {
        Optional<Customer> customer = customerService.getCustomerById(id);
        return customer.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public Customer createCustomer(@RequestBody Customer customer) {
        return customerService.createCustomer(customer);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable Long id, @RequestBody Customer customerDetails) {
        Customer updatedCustomer = customerService.updateCustomer(id, customerDetails);
        return updatedCustomer != null ? ResponseEntity.ok(updatedCustomer) : ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteCustomer(@PathVariable Long id) {
        boolean deleted = customerService.deleteCustomer(id);
        return deleted ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }
    
    @PostMapping("/{customerId}/policies/{policyId}")
    public ResponseEntity<Customer> addPolicyToCustomer(
            @PathVariable Long customerId, 
            @PathVariable Long policyId) {
        Customer updatedCustomer = customerService.addPolicyToCustomer(customerId, policyId);
        return updatedCustomer != null ? ResponseEntity.ok(updatedCustomer) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{customerId}/policies/{policyId}")
    public ResponseEntity<Customer> removePolicyFromCustomer(
            @PathVariable Long customerId, 
            @PathVariable Long policyId) {
        Customer updatedCustomer = customerService.removePolicyFromCustomer(customerId, policyId);
        return updatedCustomer != null ? ResponseEntity.ok(updatedCustomer) : ResponseEntity.notFound().build();
    }

    @GetMapping("/{customerId}/policies")
    public ResponseEntity<Set<Policy>> getCustomerPolicies(@PathVariable Long customerId) {
        Set<Policy> policies = customerService.getCustomerPolicies(customerId);
        return policies != null ? ResponseEntity.ok(policies) : ResponseEntity.notFound().build();
    }
}
