package com.azfar.walleteconomyservice.controller;

import com.azfar.walleteconomyservice.entity.Wallet;
import com.azfar.walleteconomyservice.service.RewardService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/rewards")
public class RewardController {

    private final RewardService rewardService;

    public RewardController(RewardService rewardService) {
        this.rewardService = rewardService;
    }
    @PostMapping("/{rewardId}/claim")
    public Wallet claimReward(@PathVariable Long rewardId){
        return rewardService.claimReward(rewardId);
    }
}
