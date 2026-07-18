package com.azfar.walleteconomyservice.controller;

import com.azfar.walleteconomyservice.entity.Wallet;

import com.azfar.walleteconomyservice.service.WalletService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/v1/wallets")
public class WalletController {
    private final  WalletService walletService;
    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }
    @PostMapping("/{playerId}")
    public ResponseEntity<Wallet> createWallet(@PathVariable Long playerId) {
        Wallet wallet=walletService.createWallet(playerId);
        return ResponseEntity.ok(wallet);

    }
    @GetMapping("/{playerId}")
    public ResponseEntity<Wallet> getWallet(@PathVariable Long playerId) {
        return walletService.getWallet(playerId).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PostMapping("/{playerId}/credit")
    public ResponseEntity<Wallet>
          credit(@PathVariable Long playerId, @RequestBody CreditRequest request) {
        Wallet wallet=walletService.credit(playerId, request.getAmount());
        return ResponseEntity.ok(wallet);
    }
    @PostMapping("/{playerId}/purchase")
    public ResponseEntity<Wallet>
    purchaseWallet(
            @PathVariable Long playerId,
            @RequestBody PurchaseRequest request,
            @RequestHeader("Idempotency-Key") String idempotencyKey){
        Wallet wallet = walletService.purchase(
                playerId,
                request.getItemId(),
                request.getPrice(),
                idempotencyKey);

        return ResponseEntity.ok(wallet);
    }

}
