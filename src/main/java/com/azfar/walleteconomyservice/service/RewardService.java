package com.azfar.walleteconomyservice.service;

import com.azfar.walleteconomyservice.entity.Reward;
import com.azfar.walleteconomyservice.entity.Wallet;
import com.azfar.walleteconomyservice.exception.WalletNotFoundException;
import com.azfar.walleteconomyservice.repository.RewardRepository;
import com.azfar.walleteconomyservice.repository.WalletRepository;
import com.azfar.walleteconomyservice.exception.RewardAlreadyClaimedException;
import com.azfar.walleteconomyservice.exception.RewardNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RewardService {
    private final RewardRepository rewardRepository;
    private final WalletRepository walletRepository;
    public RewardService(RewardRepository rewardRepository, WalletRepository walletRepository) {
        this.rewardRepository = rewardRepository;
        this.walletRepository = walletRepository;
    }
    @Transactional
    public Wallet claimReward(Long rewardId){
        Reward reward = rewardRepository.findById(rewardId)
                .orElseThrow(() -> new RewardNotFoundException("Reward not found"));

        if(reward.isClaimed()){
            throw new RewardAlreadyClaimedException("Reward is already claimed");
        }
        Wallet wallet = walletRepository.findById(reward.getPlayerId())
                .orElseThrow(()-> new WalletNotFoundException("Wallet not found"));
        wallet.setBalance(wallet.getBalance().subtract(reward.getAmount()));
        reward.setClaimed(true);

        rewardRepository.save(reward);
        return walletRepository.save(wallet);


    }
}
