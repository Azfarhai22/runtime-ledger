package com.azfar.walleteconomyservice.controller;

import java.math.BigDecimal;

public class PurchaseRequest {

    private String itemId;
    private BigDecimal price;

    public PurchaseRequest() {
    }

    public PurchaseRequest(String itemId, BigDecimal price) {
        this.itemId = itemId;
        this.price = price;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
