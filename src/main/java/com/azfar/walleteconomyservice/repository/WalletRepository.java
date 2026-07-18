package com.azfar.walleteconomyservice.repository;

import com.azfar.walleteconomyservice.entity.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;


@Repository
public interface WalletRepository  extends JpaRepository<Wallet, Long>{
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT w FROM Wallet w WHERE w.playerId = :playerId")
    Optional<Wallet> findByPlayerIdForUpdate(Long playerId);

}

