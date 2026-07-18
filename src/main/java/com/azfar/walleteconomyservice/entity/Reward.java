package com.azfar.walleteconomyservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.transaction.UserTransaction;

import java.math.BigDecimal;

@Entity
@Table(name="reward")
public class Reward {
    @Id
    private Long rewardId;
    private Long playerId;
    private BigDecimal amount;
    private boolean claimed;
    public Reward() {
    }
    public Reward(long rewardId,Long playerId, BigDecimal amount, boolean claimed) {
        this.rewardId= rewardId;
        this.playerId = playerId;
        this.amount = amount;
        this.claimed = claimed;
    }

    public Long getRewardId() {
        return rewardId;
    }
    public void setRewardId(Long rewardId) {
        this.rewardId = rewardId;
    }
    public Long getPlayerId() {
        return playerId;
    }
    public void setPlayerId(Long playerId) {
        this.playerId = playerId;
    }
    public BigDecimal getAmount() {
        return amount;
    }
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
    public boolean isClaimed() {
        return claimed;
    }
    public void setClaimed(boolean claimed) {
        this.claimed = claimed;
    }
}
