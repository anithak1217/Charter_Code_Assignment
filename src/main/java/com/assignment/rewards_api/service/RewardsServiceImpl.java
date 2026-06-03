package com.assignment.rewards_api.service;

import java.time.Month;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.lang.Nullable;
import org.springframework.stereotype.Service;

import com.assignment.rewards_api.dto.*;
import com.assignment.rewards_api.entity.*;
import com.assignment.rewards_api.exception.ResourceNotFoundException;
import com.assignment.rewards_api.repository.*;
import com.assignment.rewards_api.util.RewardCalculator;

@Service
public class RewardsServiceImpl
        implements RewardsService {

    private final CustomerRepository customerRepository;
    private final TransactionRepository transactionRepository;

    public RewardsServiceImpl(
            CustomerRepository customerRepository,
            TransactionRepository transactionRepository) {

        this.customerRepository = customerRepository;
        this.transactionRepository = transactionRepository;
    }

    @Override
    public RewardResponseDto getRewards(@Nullable Long customerId) {

        @SuppressWarnings("null")
        Customer customer =
                customerRepository.findById(customerId)
                .orElseThrow(() ->
                     new ResourceNotFoundException(
                     "Customer not found"));

        List<CustomerTransaction> transactions =
                transactionRepository
                        .findByCustomerCustomerId(customerId);

        Map<Month,Integer> monthlyMap =
                transactions.stream()
                .collect(Collectors.groupingBy(
                     t -> t.getTransactionDate().getMonth(),
                     Collectors.summingInt(
                          t -> RewardCalculator
                               .calculateReward(
                                   t.getAmount()))));

        List<MonthlyRewardDto> monthlyRewards =
                monthlyMap.entrySet()
                .stream()
                .map(e -> new MonthlyRewardDto(
                        e.getKey().name(),
                        e.getValue()))
                .collect(Collectors.toList());

        Integer total =
                monthlyRewards.stream()
                .mapToInt(m -> m.getRewardPoints())
                .sum();

        RewardResponseDto dto =
                new RewardResponseDto();

        dto.setCustomerId(customer.getCustomerId());
        dto.setCustomerName(customer.getCustomerName());
        dto.setMonthlyRewards(monthlyRewards);
        dto.setTotalRewards(total);

        return dto;
    }
}
