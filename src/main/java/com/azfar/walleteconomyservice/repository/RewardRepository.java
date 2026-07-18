package com.azfar.walleteconomyservice.repository;

import com.azfar.walleteconomyservice.entity.Reward;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RewardRepository extends JpaRepository<Reward,Long> {
}
