package com.azfar.walleteconomyservice.exception;

public class RewardNotFoundException extends RuntimeException{
    public RewardNotFoundException(String message){
        super(message);
    }
}
