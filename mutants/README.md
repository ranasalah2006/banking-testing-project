| ID | Original | Mutated | Defect | Detecting Input | Result |
|---|---|---|---|---|---|
| M1 | `amount <= 0` | `amount < 0` | Allows zero deposits | Deposit amount = 0 | Killed |
| M2 | Closed account check exists | Closed account check removed | Allows deposits into Closed accounts | Deposit into a Closed account | Killed |
| M3 | `balance += amount` | `balance -= amount` | Decreases balance during deposit | Valid deposit | Killed |
| M4 | `amount > balance` | `amount >= balance` | Rejects withdrawal of the exact balance | Withdraw exact balance | Killed |
| M5 | Suspended account check exists | Suspended account check removed | Allows withdrawals from Suspended accounts | Withdraw from a Suspended account | Killed |
| M6 | `balance -= amount` | `balance += amount` | Increases balance during withdrawal | Valid withdrawal | Killed |

**Mutation Score: 6/6 = 100%**


bash mutants/mutants/run_mutants.sh
