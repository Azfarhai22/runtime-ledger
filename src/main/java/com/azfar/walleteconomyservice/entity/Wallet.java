package com.azfar.walleteconomyservice.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "wallet")
 public class Wallet {
    @Id
    private Long playerId;
    private BigDecimal balance;


    public Wallet() {
    }

        public Wallet (Long playerId, BigDecimal balance){
            this.playerId = playerId;
            this.balance = balance;

        }

        public Long getPlayerId() {
            return playerId;
        }

        public void setPlayerId(Long playerId) {
            this.playerId = playerId;
        }
        public BigDecimal getBalance() {
            return balance;
        }

        public void setBalance(BigDecimal balance) {
            this.balance = balance;
        }


    }






