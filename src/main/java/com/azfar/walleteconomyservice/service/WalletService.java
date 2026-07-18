package com.azfar.walleteconomyservice.service;

import com.azfar.walleteconomyservice.entity.Wallet;
import com.azfar.walleteconomyservice.repository.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.azfar.walleteconomyservice.exception.InsufficientBalanceException;
import com.azfar.walleteconomyservice.entity.Inventory;
import com.azfar.walleteconomyservice.repository.InventoryRepository;
import com.azfar.walleteconomyservice.exception.WalletNotFoundException;
import com.azfar.walleteconomyservice.entity.IdempotencyKey;
import com.azfar.walleteconomyservice.repository.IdempotencyKeyRepository;
import com.azfar.walleteconomyservice.exception.DuplicateRequestException;

import java.math.BigDecimal;
import java.util.Optional;


@Service
public class WalletService {

    private final WalletRepository walletRepository;
    private final InventoryRepository inventoryRepository;
    private final IdempotencyKeyRepository idempotencyKeyRepository;

    public WalletService(WalletRepository walletRepository,
                         InventoryRepository inventoryRepository,
                         IdempotencyKeyRepository idempotencyKeyRepository) {

        this.walletRepository = walletRepository;
        this.inventoryRepository = inventoryRepository;
        this.idempotencyKeyRepository = idempotencyKeyRepository;
    }
    public Wallet createWallet(Long playerId) {
        Wallet wallet = new Wallet(playerId, BigDecimal.ZERO);
        return walletRepository.save(wallet);
    }

    public  Optional<Wallet> getWallet(Long playerId) {
        return walletRepository.findById(playerId);
    }
    @Transactional
    public Wallet credit(Long playerId, BigDecimal amount) {
        Wallet wallet = walletRepository.findByPlayerIdForUpdate(playerId)
                .orElseThrow(() -> new WalletNotFoundException("Wallet not found"));
        wallet.setBalance(wallet.getBalance().add(amount));
        return walletRepository.save(wallet);

    }
    @Transactional
    public Wallet purchase(Long playerId,
                           String itemId,
                           BigDecimal price,
                           String idempotencyKey) {
        if (idempotencyKeyRepository.existsById(idempotencyKey)) {
            throw new DuplicateRequestException("Duplicate request");
        }

        idempotencyKeyRepository.save(new IdempotencyKey(idempotencyKey));
        Wallet wallet = walletRepository.findByPlayerIdForUpdate(playerId)
                .orElseThrow(() -> new WalletNotFoundException("Wallet not found"));

        if (wallet.getBalance().compareTo(price) < 0) {
            throw new InsufficientBalanceException("Insufficient balance");
        }
            wallet.setBalance(wallet.getBalance().subtract(price));
        Inventory inventory = new Inventory(itemId, playerId);
        inventoryRepository.save(inventory);
            return walletRepository.save(wallet);

    }
}
