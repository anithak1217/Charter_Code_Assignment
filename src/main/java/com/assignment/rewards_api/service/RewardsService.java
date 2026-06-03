package com.assignment.rewards_api.service;

import org.springframework.lang.NonNull;

import com.assignment.rewards_api.dto.RewardResponseDto;

public interface RewardsService {

    RewardResponseDto getRewards(@NonNull Long customerId);
}
