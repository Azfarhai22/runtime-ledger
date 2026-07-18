package com.azfar.walleteconomyservice.exception;

public class RewardAlreadyClaimedException extends RuntimeException{
    public RewardAlreadyClaimedException(String message){
        super(message);
    }
}
