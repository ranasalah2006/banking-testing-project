# Member 1 – Mutation Testing Report

## 1. Objective

The objective of mutation testing is to evaluate the effectiveness of the test suite by introducing small changes (mutations) into the original source code.

A mutant is considered **Killed** when at least one test detects the introduced change and fails as expected.

## 2. Target

The mutation testing was performed on the following methods in `Account.java`:

- `deposit()`
- `withdraw()`

The original `Account.java` file was not permanently modified. Mutations were applied temporarily by the mutation testing script.

## 3. Mutants Description and Results

Six mutants (M1–M6) were introduced.

| Mutant | Mutation Description | Defect Introduced | Test Case / Input | Result |
|---|---|---|---|---|
| M1 | Changed `amount <= 0` to `amount < 0` | Allows a zero deposit | Deposit amount = 0 | Killed |
| M2 | Removed the Closed account check from `deposit()` | Allows deposits into Closed accounts | Deposit into a Closed account | Killed |
| M3 | Changed `balance += amount` to `balance -= amount` | Decreases the balance instead of increasing it | Valid deposit amount | Killed |
| M4 | Changed `amount > balance` to `amount >= balance` | Rejects withdrawal of the exact balance | Withdraw the exact account balance | Killed |
| M5 | Removed the Suspended account check from `withdraw()` | Allows withdrawals from Suspended accounts | Withdraw from a Suspended account | Killed |
| M6 | Changed `balance -= amount` to `balance += amount` | Increases the balance instead of decreasing it | Valid withdrawal amount | Killed |

## 4. Mutation Testing Execution

The mutation testing script was executed using:

```bash
bash mutants/mutants/run_mutants.sh
```

The script runs the following test classes:

- `AccountBlackboxTest`
- `AccountBranchCoverageTest`
- `AccountMutationSuiteTest`

All six introduced mutants were successfully detected by the test suite.

## 5. Mutation Score

The mutation score is calculated using:

\[
Mutation\ Score =
\frac{Killed\ Mutants}{Total\ Mutants - Equivalent\ Mutants}
\times 100
\]

In this project:

- Total Mutants = 6
- Killed Mutants = 6
- Equivalent Mutants = 0

\[
Mutation\ Score = \frac{6}{6} \times 100 = 100\%
\]

**Final Mutation Score: 100%**

## 6. Conclusion

The test suite successfully detected all six introduced mutants.

This indicates that the tests are effective at detecting the specific faults introduced in the `deposit()` and `withdraw()` methods.

After the mutation testing process, the original `Account.java` file was restored. No permanent changes were made to the production source code.

**Note:** The 100% mutation score applies only to the six mutants introduced in this experiment. It does not mean that the entire application is free of defects.
