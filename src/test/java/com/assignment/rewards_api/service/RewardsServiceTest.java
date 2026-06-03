package com.assignment.rewards_api.service;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import com.assignment.rewards_api.dto.RewardResponseDto;
import com.assignment.rewards_api.entity.Customer;
import com.assignment.rewards_api.entity.CustomerTransaction;
import com.assignment.rewards_api.repository.CustomerRepository;
import com.assignment.rewards_api.repository.TransactionRepository;

@ExtendWith(MockitoExtension.class)
class RewardsServiceTest {

    @Mock
    CustomerRepository customerRepository;

    @Mock
    TransactionRepository transactionRepository;

    @InjectMocks
    RewardsServiceImpl rewardsService;

    @Test
    void shouldCalculateRewards() {

        Customer customer = new Customer();
        customer.setCustomerId(1L);
        customer.setCustomerName("John");

        when(customerRepository.findById(1L))
            .thenReturn(Optional.of(customer));

        List<CustomerTransaction> transactions =
                Arrays.asList(
                buildTxn(120),
                buildTxn(75));

        when(transactionRepository
            .findByCustomerCustomerId(1L))
            .thenReturn(transactions);

        RewardResponseDto response =
                rewardsService.getRewards(1L);

        assertEquals(
                115,
                response.getTotalRewards());
    }

    private CustomerTransaction buildTxn(double amount){
       CustomerTransaction t =
              new CustomerTransaction();
       t.setAmount(amount);
       t.setTransactionDate(LocalDate.now());
       return t;
    }
}
