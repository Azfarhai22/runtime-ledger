package com.azfar.walleteconomyservice.repository;

import com.azfar.walleteconomyservice.entity.IdempotencyKey;
import org.springframework.data.jpa.repository.JpaRepository;


public interface IdempotencyKeyRepository extends JpaRepository<IdempotencyKey, String> {
}
