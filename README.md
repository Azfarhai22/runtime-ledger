# Wallet Economy Service

## Overview

Wallet Economy Service is a Spring Boot REST API that allows players to manage their wallets, purchase items, and claim rewards. The service ensures transactional consistency, idempotent request handling, and safe concurrent wallet operations.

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

## Features

- Create Wallet
- Credit Wallet
- Purchase Item
- Claim Reward
- Inventory Management
- Duplicate Request Prevention
- Concurrent Request Protection
- Transaction Management
- Pessimistic Locking for Concurrent Updates
- Global Exception Handling

---

## REST APIs

### Create Wallet

**POST**

```
/v1/wallets/{playerId}
```

Creates a new wallet for the specified player.

---

### Get Wallet

**GET**

```
/v1/wallets/{playerId}
```

Returns the current wallet balance.

---

### Credit Wallet

**POST**

```
/v1/wallets/{playerId}/credit
```

Credits the specified amount to the player's wallet.

---

### Purchase Item

**POST**

```
/v1/wallets/{playerId}/purchase
```

**Header**

```
Idempotency-Key
```

Purchases an item after validating wallet balance and preventing duplicate requests.

---

### Claim Reward

**POST**

```
/v1/rewards/{rewardId}/claim
```

Claims the specified reward for the player.

---

## Build

Build the project using Maven Wrapper:

```bash
.\mvnw.cmd clean package
```

---

## Run

Run the application:

```bash
.\mvnw.cmd spring-boot:run
```

---

## Docker

Build the Docker image:

```bash
docker build -t wallet-service .
```

Run the application with PostgreSQL using Docker Compose:

```bash
docker-compose up --build
```

---

## Testing

Run all unit tests:

```bash
.\mvnw.cmd test
```

The project includes unit tests for the following scenarios:

- Wallet Creation
- Wallet Credit
- Successful Purchase
- Insufficient Balance
- Duplicate Request Handling
- Wallet Not Found

All tests pass successfully using JUnit 5 and Mockito.

---

## API Usage

### Create Wallet

```bash
curl -X POST http://localhost:8080/v1/wallets/1
```

---

### Get Wallet

```bash
curl http://localhost:8080/v1/wallets/1
```

---

### Credit Wallet

```bash
curl -X POST http://localhost:8080/v1/wallets/1/credit \
-H "Content-Type: application/json" \
-d "{\"amount\":100}"
```

---

### Purchase Item

```bash
curl -X POST http://localhost:8080/v1/wallets/1/purchase \
-H "Content-Type: application/json" \
-H "Idempotency-Key: purchase-001" \
-d "{\"itemId\":\"sword\",\"price\":50}"
```

---

### Claim Reward

```bash
curl -X POST http://localhost:8080/v1/rewards/1/claim
```

---

## Project Structure

```text
wallet-economy-service
│
├── src
│   ├── main
│   └── test
├── Dockerfile
├── docker-compose.yml
├── README.md
├── DESIGN.md
├── RESILIENCE.md
├── AI_DISCLOSURE.md
├── pom.xml
└── .gitignore
```

---

## Author

Azfar Hai