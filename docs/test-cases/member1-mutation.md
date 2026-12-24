# Member 1 – Mutation Testing Report

## 1. Introduction

Mutation Testing was performed to evaluate the effectiveness of the test cases written for the `Account` class.

The main objective was to introduce small changes (mutations) into the original source code and check whether the existing tests could detect these changes.

Six mutants (M1–M6) were tested.

## 2. Mutation Testing Setup

- **Target class:** `Account.java`
- **Testing framework:** JUnit 5
- **Build tool:** Maven
- **Mutants directory:** `mutants/mutants/`
- **Test classes used:**
  - `AccountBlackboxTest`
  - `AccountBranchCoverageTest`
  - `AccountMutationSuiteTest`

The original `Account.java` was backed up before testing. Each mutant temporarily replaced the original file, and the original file was restored after the mutation testing process.

## 3. Mutants Description and Results

| Mutant | Code Modification | Expected Behavior | Result |
|---|---|---|---|
| M1 | Changed deposit condition from `amount <= 0` to `amount < 0` | Zero deposit should be rejected. | KILLED |
| M2 | Removed the Closed account check from `deposit()`. | Closed accounts should reject deposits. | KILLED |
| M3 | Changed `balance += amount` to `balance -= amount` in `deposit()`. | Deposits should increase the balance. | KILLED |
| M4 | Changed `amount > balance` to `amount >= balance` in `withdraw()`. | Withdrawing the exact balance should be allowed. | KILLED |
| M5 | Removed the Suspended account check from `withdraw()`. | Suspended accounts should reject withdrawals. | KILLED |
| M6 | Changed `balance -= amount` to `balance += amount` in `withdraw()`. | Withdrawals should decrease the balance. | KILLED |

## 4. Tests Responsible for Killing Mutants

| Mutant | Killing Test | Reason |
|---|---|---|
| M1 | `testZeroDeposit()` | Detects that a zero deposit is incorrectly accepted. |
| M2 | `testDepositIntoClosedAccount()` | Detects that deposits into Closed accounts are incorrectly accepted. |
| M3 | `testValidDepositAndWithdraw()` | Detects that deposit decreases the balance instead of increasing it. |
| M4 | `testWithdrawExactBalance()` | Detects that withdrawing the exact balance is incorrectly rejected. |
| M5 | `testWithdrawFromSuspendedAccount()` | Detects that withdrawals from Suspended accounts are incorrectly accepted. |
| M6 | `testValidDepositAndWithdraw()` | Detects that withdrawal increases the balance instead of decreasing it. |

## 5. Mutation Testing Results

All six mutants were successfully killed by the test suite.

- Total mutants: 6
- Killed mutants: 6
- Survived mutants: 0
- Mutation score: 100%

### Mutation Score Calculation

Mutation Score is calculated using:

\[
Mutation\ Score =
\frac{Killed\ Mutants}{Total\ Mutants}
\times 100
\]

\[
= \frac{6}{6} \times 100 = 100\%
\]

## 6. Conclusion

The mutation testing results show that all six introduced code mutations were detected by the existing test cases.

This indicates that the tests are effective at detecting incorrect behavior in the deposit and withdrawal operations of the `Account` class.

The original production code was restored after testing and was not permanently modified.

**Final Result: 6 out of 6 mutants killed (100% Mutation Score).**
