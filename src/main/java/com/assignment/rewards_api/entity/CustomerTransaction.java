package com.assignment.rewards_api.entity;

import java.time.LocalDate;

import javax.persistence.*;

@Entity
@Table(name="CUSTOMER_TRANSACTION")
public class CustomerTransaction {

    @Id
    @Column(name="TRANSACTION_ID")
    private Long transactionId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="CUSTOMER_ID")
    private Customer customer;

    @Column(name="AMOUNT")
    private Double amount;

    @Column(name="TRANSACTION_DATE")
    private LocalDate transactionDate;

    public Long getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(Long transactionId) {
        this.transactionId = transactionId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public LocalDate getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDate transactionDate) {
        this.transactionDate = transactionDate;
    }
}
