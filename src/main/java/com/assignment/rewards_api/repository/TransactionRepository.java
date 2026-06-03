package com.assignment.rewards_api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.assignment.rewards_api.entity.CustomerTransaction;

@Repository
public interface TransactionRepository
        extends JpaRepository<CustomerTransaction,Long> {

    List<CustomerTransaction>
        findByCustomerCustomerId(Long customerId);
}
