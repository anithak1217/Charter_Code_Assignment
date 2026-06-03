package com.assignment.rewards_api.util;

public final class RewardCalculator {

    private RewardCalculator() {}

    public static int calculateReward(double amount) {

        int points = 0;

        if(amount > 100) {

            points += (int)((amount - 100) * 2);

            points += 50;

        } else if(amount > 50) {

            points += (int)(amount - 50);
        }

        return points;
    }
}
