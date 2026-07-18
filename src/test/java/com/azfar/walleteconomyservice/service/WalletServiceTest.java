package com.azfar.walleteconomyservice.service;

import com.azfar.walleteconomyservice.entity.IdempotencyKey;
import com.azfar.walleteconomyservice.entity.Inventory;
import com.azfar.walleteconomyservice.entity.Wallet;
import com.azfar.walleteconomyservice.exception.DuplicateRequestException;
import com.azfar.walleteconomyservice.exception.InsufficientBalanceException;
import com.azfar.walleteconomyservice.exception.WalletNotFoundException;
import com.azfar.walleteconomyservice.repository.IdempotencyKeyRepository;
import com.azfar.walleteconomyservice.repository.InventoryRepository;
import com.azfar.walleteconomyservice.repository.WalletRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WalletServiceTest {

    @Mock
    private WalletRepository walletRepository;

    @Mock
    private InventoryRepository inventoryRepository;

    @Mock
    private IdempotencyKeyRepository idempotencyKeyRepository;

    @InjectMocks
    private WalletService walletService;

    @Test
    void shouldCreateWallet() {

        Wallet wallet = new Wallet(101L, BigDecimal.ZERO);

        when(walletRepository.save(any(Wallet.class))).thenReturn(wallet);

        Wallet result = walletService.createWallet(101L);

        assertNotNull(result);
        assertEquals(101L, result.getPlayerId());
        assertEquals(BigDecimal.ZERO, result.getBalance());

        verify(walletRepository, times(1)).save(any(Wallet.class));
    }

    @Test
    void shouldCreditWallet() {

        Wallet wallet = new Wallet(101L, new BigDecimal("100"));

        when(walletRepository.findByPlayerIdForUpdate(101L))
                .thenReturn(Optional.of(wallet));

        when(walletRepository.save(any(Wallet.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Wallet result = walletService.credit(101L, new BigDecimal("50"));

        assertEquals(new BigDecimal("150"), result.getBalance());

        verify(walletRepository).findByPlayerIdForUpdate(101L);
        verify(walletRepository).save(wallet);
    }

    @Test
    void shouldPurchaseItemSuccessfully() {

        Wallet wallet = new Wallet(101L, new BigDecimal("500"));

        when(idempotencyKeyRepository.existsById("abc123"))
                .thenReturn(false);

        when(walletRepository.findByPlayerIdForUpdate(101L))
                .thenReturn(Optional.of(wallet));

        when(walletRepository.save(any(Wallet.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Wallet result = walletService.purchase(
                101L,
                "sword_001",
                new BigDecimal("100"),
                "abc123"
        );

        assertEquals(new BigDecimal("400"), result.getBalance());

        verify(idempotencyKeyRepository).save(any(IdempotencyKey.class));
        verify(inventoryRepository).save(any(Inventory.class));
        verify(walletRepository).save(wallet);
    }

    @Test
    void shouldThrowInsufficientBalanceException() {

        Wallet wallet = new Wallet(101L, new BigDecimal("50"));

        when(idempotencyKeyRepository.existsById("abc123"))
                .thenReturn(false);

        when(walletRepository.findByPlayerIdForUpdate(101L))
                .thenReturn(Optional.of(wallet));

        assertThrows(
                InsufficientBalanceException.class,
                () -> walletService.purchase(
                        101L,
                        "sword_001",
                        new BigDecimal("100"),
                        "abc123")
        );

        verify(walletRepository, never()).save(any());
    }

    @Test
    void shouldThrowDuplicateRequestException() {

        when(idempotencyKeyRepository.existsById("abc123"))
                .thenReturn(true);

        assertThrows(
                DuplicateRequestException.class,
                () -> walletService.purchase(
                        101L,
                        "sword_001",
                        new BigDecimal("100"),
                        "abc123")
        );

        verify(walletRepository, never()).findByPlayerIdForUpdate(anyLong());
    }

    @Test
    void shouldThrowWalletNotFoundException() {

        when(idempotencyKeyRepository.existsById("abc123"))
                .thenReturn(false);

        when(walletRepository.findByPlayerIdForUpdate(101L))
                .thenReturn(Optional.empty());

        assertThrows(
                WalletNotFoundException.class,
                () -> walletService.purchase(
                        101L,
                        "sword_001",
                        new BigDecimal("100"),
                        "abc123")
        );
    }

}
