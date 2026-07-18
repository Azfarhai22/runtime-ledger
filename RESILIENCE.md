# Wallet Economy Service - Resilience Document

## Objective

The service is designed to ensure reliable wallet operations even under concurrent requests and duplicate API calls.

---

## Idempotency

Purchase requests require an Idempotency-Key header.

Workflow:

1. Check if the key already exists.
2. If yes, reject the duplicate request.
3. If no, save the key.
4. Execute the transaction.

This prevents duplicate purchases caused by retries.

---

## Database Transactions

All wallet updates are executed inside @Transactional methods.

Benefits:

- Atomic execution
- Automatic rollback
- Consistent database state

---

## Concurrency Protection

Wallet updates use:

PESSIMISTIC_WRITE lock

Benefits:

- Prevents two users from updating the same wallet simultaneously.
- Eliminates race conditions.
- Prevents double spending.

---

## Failure Handling

Custom exceptions are used for predictable failures.

Examples:

- Wallet not found
- Insufficient balance
- Duplicate request
- Reward already claimed

Each exception returns an appropriate HTTP status code.

---

## Data Consistency

The application ensures:

- Wallet balance remains accurate.
- Inventory is only updated after successful payment.
- Rewards cannot be claimed twice.
- Duplicate purchase requests are rejected.

---

## Reliability

The service provides:

- Transaction safety
- Duplicate request protection
- Concurrent update protection
- Centralized exception handling
- Unit tested business logic