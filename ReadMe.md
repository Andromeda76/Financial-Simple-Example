## Design Decisions & Trade-offs

### Is the solution correct?
Yes. The transfer is executed inside a single `@Transactional` boundary.
Debit, credit, and transaction state change are committed atomically or rolled back together.

### Does it behave predictably under concurrency?
Yes. `PESSIMISTIC_WRITE` is used when modifying accounts.
For transfers involving two accounts, locks are acquired in a deterministic order to prevent deadlocks.

### Is idempotency implemented correctly?
`TransactionLedger` has a unique `transactionNaturalId` and only transactions in `STARTED` state can be executed.

A production API should preferably accept a client-provided idempotency key to handle request retries.

### Is the transfer reliable?
Yes. Source debit and target credit are performed in the same database transaction.
Any failure causes the transaction to roll back.

### Are sensitive scenarios tested?
The important test cases are:

- Successful transfer
- Insufficient balance
- Concurrent transfers from the same account
- Concurrent transfers to the same target account
- Concurrent opposite-direction transfers (`A → B`, `B → A`)
- Duplicate transaction execution
- Transaction rollback
- Source and target being the same account

### Why these technical decisions?
- `@Transactional` → atomic transfer
- `PESSIMISTIC_WRITE` → safe concurrent balance updates
- Deterministic lock ordering → prevents deadlocks
- `@Version` → additional optimistic concurrency protection
- `TransactionLedger` → transaction state and idempotency tracking

### Limitations / Trade-offs
Pessimistic locking provides strong and predictable consistency, but high-contention accounts may cause waiting and reduced throughput.

For highly scalable systems, optimistic locking with retry, atomic database updates, or event-driven/ledger-based architectures could be considered.