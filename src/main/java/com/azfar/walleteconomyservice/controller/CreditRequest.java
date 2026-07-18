package com.azfar.walleteconomyservice.controller;


import java.math.BigDecimal;

public class CreditRequest {
    private BigDecimal amount;

    public CreditRequest(){

    }
    public BigDecimal getAmount() {
        return amount;
    }
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
