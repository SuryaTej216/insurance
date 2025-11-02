package com.insurance.demo.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.*;

@Entity
@Table(name = "policies")
public class Policy {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(unique = true, nullable = false)
    private String policyNumber;
    
    @Column(nullable = false)
    private String type;
    
    private Double premium;
    
    private Double coverageAmount;
    
    @ManyToMany(mappedBy = "policies", fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<Customer> customers = new HashSet<>();
    
    // Constructors
    public Policy() {}
    
    public Policy(String policyNumber, String type, Double premium, Double coverageAmount) {
        this.policyNumber = policyNumber;
        this.type = type;
        this.premium = premium;
        this.coverageAmount = coverageAmount;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getPolicyNumber() { return policyNumber; }
    public void setPolicyNumber(String policyNumber) { this.policyNumber = policyNumber; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public Double getPremium() { return premium; }
    public void setPremium(Double premium) { this.premium = premium; }
    
    public Double getCoverageAmount() { return coverageAmount; }
    public void setCoverageAmount(Double coverageAmount) { this.coverageAmount = coverageAmount; }
    
    public Set<Customer> getCustomers() { return customers; }
    public void setCustomers(Set<Customer> customers) { this.customers = customers; }
}
