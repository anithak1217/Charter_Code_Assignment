package com.assignment.rewards_api.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RewardCalculatorTest {

    @Test
    void shouldReturn90Points() {

        assertEquals(
                90,
                RewardCalculator
                .calculateReward(120));
    }

    @Test
    void shouldReturn25Points() {

        assertEquals(
                25,
                RewardCalculator
                .calculateReward(75));
    }

    @Test
    void shouldReturn0Points() {

        assertEquals(
                0,
                RewardCalculator
                .calculateReward(40));
    }

    @Test
    void shouldReturn250Points() {

        assertEquals(
                250,
                RewardCalculator
                .calculateReward(200));
    }
}