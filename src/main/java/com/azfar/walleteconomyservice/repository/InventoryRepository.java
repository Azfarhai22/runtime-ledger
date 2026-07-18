package com.azfar.walleteconomyservice.repository;

import com.azfar.walleteconomyservice.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory,String> {
    List<Inventory> findByPlayerId(Long playerId);
}
