# Mutants (Member 1)

One folder per mutant (`M1/Account.java` ... `M6/Account.java`), each a copy of `Account.java` with ONE change.
Run everything automatically: `bash mutants/run_mutants.sh` (restores the original at the end).
Never edit `src/main/java/bank/Account.java` itself.

Workflow per mutant:
1. Copy `Account.java` over with the mutant version (or use a git branch `mutant-M1`).
2. Run `mvn test`.
3. Record result in the kill table (Killed / Survived / Equivalent).
4. Restore the original.

| ID | Original | Mutated | Defect | Detecting input |
|----|----------|---------|--------|-----------------|
| M1 | `amount <= 0` | `amount < 0` | | |
| M2 | Closed check in deposit | removed | | |
| M3 | `balance += amount` | `balance -= amount` | | |
| M4 | `amount > balance` | `amount >= balance` | | |
| M5 | Suspended check in withdraw | removed | | |
| M6 | `balance -= amount` | `balance += amount` | | |
