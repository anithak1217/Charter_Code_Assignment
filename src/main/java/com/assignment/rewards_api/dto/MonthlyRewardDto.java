package com.assignment.rewards_api.dto;

public class MonthlyRewardDto {

    private String month;
    private Integer rewardPoints;

    public MonthlyRewardDto() {}

    public MonthlyRewardDto(String month,
                            Integer rewardPoints) {
        this.month = month;
        this.rewardPoints = rewardPoints;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public Integer getRewardPoints() {
        return rewardPoints;
    }

    public void setRewardPoints(Integer rewardPoints) {
        this.rewardPoints = rewardPoints;
    }
}
