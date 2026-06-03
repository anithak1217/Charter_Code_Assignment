package com.assignment.rewards_api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.assignment.rewards_api.dto.RewardResponseDto;
import com.assignment.rewards_api.service.RewardsService;

@RestController
@RequestMapping("/api/rewards")
public class RewardsController {

    private final RewardsService rewardsService;

    public RewardsController(
            RewardsService rewardsService) {
        this.rewardsService = rewardsService;
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<RewardResponseDto>
        getRewards(@PathVariable Long customerId) {

        return ResponseEntity.ok(
                rewardsService.getRewards(customerId));
    }
}