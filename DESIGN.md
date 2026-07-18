# Wallet Economy Service - Design Document

## Overview

The Wallet Economy Service is a Spring Boot based backend application that manages player wallets, purchases, and reward claims. The service ensures data consistency, prevents duplicate transactions, and supports concurrent requests safely.

---

## Technology Stack

- Java 21
- Spring Boot 3.5.x
- Spring Data JPA
- PostgreSQL
- Maven
- Docker
- JUnit 5
- Mockito

---

## Project Architecture

The project follows a layered architecture.

Controller Layer
- Handles HTTP requests.
- Validates client input.
- Calls service layer.

Service Layer
- Contains business logic.
- Handles transactions.
- Performs balance validation.
- Prevents duplicate requests.
- Manages reward claiming.

Repository Layer
- Uses Spring Data JPA.
- Interacts with PostgreSQL.
- Uses pessimistic locking for concurrent wallet updates.

Database Layer
- Stores wallet, inventory, rewards, and idempotency keys.

---

## Database Tables

### Wallet

Stores player's balance.

Fields
- player_id
- balance

---

### Inventory

Stores purchased items.

Fields
- player_id
- item_id

---

### Reward

Stores available rewards.

Fields
- reward_id
- player_id
- amount
- claimed

---

### Idempotency Key

Prevents duplicate requests.

Fields
- id

---

## API Endpoints

POST /v1/wallets/{playerId}

Creates wallet.

---

GET /v1/wallets/{playerId}

Returns wallet information.

---

POST /v1/wallets/{playerId}/credit

Credits wallet balance.

---

POST /v1/wallets/{playerId}/purchase

Purchases an item.

---

POST /v1/rewards/{rewardId}/claim

Claims reward.

---

## Transaction Management

All balance modification operations use @Transactional.

This guarantees:

- Atomic updates
- Rollback on failure
- Database consistency

---

## Concurrency Handling

Wallet updates use pessimistic locking.

This prevents:

- Double spending
- Race conditions
- Lost updates

---

## Exception Handling

Global exception handling returns meaningful HTTP responses.

Exceptions include:

- WalletNotFoundException
- InsufficientBalanceException
- DuplicateRequestException
- RewardNotFoundException
- RewardAlreadyClaimedException

---

## Testing

Unit testing is implemented using:

- JUnit 5
- Mockito

Business scenarios tested include:

- Wallet creation
- Wallet credit
- Successful purchase
- Insufficient balance
- Duplicate request
- Wallet not found