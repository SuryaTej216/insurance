package com.insurance.demo.repository;

import com.insurance.demo.model.Policy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PolicyRepository extends JpaRepository<Policy, Long> {
    Page<Policy> findAll(Pageable pageable);
    Policy findByPolicyNumber(String policyNumber);
}
