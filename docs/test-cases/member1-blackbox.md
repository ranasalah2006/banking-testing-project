# Member 1 – Black-box Testing Documentation

## 1. Introduction

Black-box testing verifies the external behavior of the banking system without examining its internal implementation.

The following techniques were used:

- Equivalence Partitioning (EP)
- Boundary Value Analysis (BVA)
- Test Case Design
- Validation of expected and actual results

The tests cover the `deposit()`, `withdraw()`, and `transfer()` operations.

**Execution Result:** 33 tests passed successfully.

---

## 2. Equivalence Partitioning (EP)

Equivalence Partitioning divides input data into groups that are expected to behave similarly. One or more representative values are selected from each group.

### 2.1 Deposit – Equivalence Classes

| Class | Input / Condition | Expected Result | Test |
|---|---|---|---|
| Valid | Positive amount, Verified account | Deposit succeeds | `testValidDeposit()` |
| Invalid | Negative amount | Deposit rejected | `testBB01NegativeDeposit()` |
| Invalid | Zero amount | Deposit rejected | `testZeroDeposit()` |
| Invalid | Closed account | Deposit rejected | `testDepositToClosedAccount()` |
| Suspended | Suspended account | Deposit succeeds according to current implementation | `testDepositToSuspendedAccount()` |

**Observation:** The current implementation allows deposits into Suspended accounts. This behavior is tested as implemented. Another team test expects the opposite behavior, so this difference should be reviewed against the project requirements.

### 2.2 Withdraw – Equivalence Classes

| Class | Input / Condition | Expected Result | Test |
|---|---|---|---|
| Valid | Positive amount within balance | Withdrawal succeeds | `testValidWithdraw()` |
| Valid | Positive amount within balance (BB02) | Withdrawal succeeds | `testBB02ValidWithdraw()` |
| Invalid | Zero amount | Withdrawal rejected | `testZeroWithdraw()` |
| Invalid | Negative amount | Withdrawal rejected | `testNegativeWithdraw()` |
| Invalid | Closed account | Withdrawal rejected | `testWithdrawFromClosedAccount()` |
| Invalid | Suspended account | Withdrawal rejected | `testWithdrawFromSuspendedAccount()` |
| Invalid | Amount greater than balance | Withdrawal rejected | `testWithdrawMoreThanBalance()` |

### 2.3 Transfer – Equivalence Classes

| Class | Input / Condition | Expected Result | Test |
|---|---|---|---|
| Valid | Amount within limit and sender balance | Transfer succeeds | `testValidTransfer()` |
| Invalid | Amount exceeds transfer limit | Transfer rejected | `testTransferExceedsLimit()` |
| Invalid | Amount exceeds sender balance | Transfer rejected | `testTransferExceedsBalance()` |
| Invalid | Sender account is Closed | Transfer rejected | `testTransferFromClosedAccount()` |
| Invalid | Sender account is Suspended | Transfer rejected | `testTransferFromSuspendedAccount()` |
| Invalid | Receiver account is Closed | Transfer rejected | `testTransferToClosedAccount()` |
| Invalid | Receiver is null | Transfer rejected | `testTransferToNullAccount()` |
| Invalid | Amount is zero | Transfer rejected | `testZeroTransfer()` |
| Invalid | Amount is negative | Transfer rejected | `testNegativeTransfer()` |

---

## 3. Boundary Value Analysis (BVA)

Boundary Value Analysis tests values at or near important input boundaries.

### 3.1 Deposit – Test Values

| Test Value | Input | Expected Result | Test |
|---|---:|---|---|
| Minimum positive amount | 0.01 | Accepted | `testSmallPositiveDeposit()` |
| Representative amount equal to balance | 1000 | Accepted | `testDepositEqualToBalance()` |
| Representative amount above balance | 1000.01 | Accepted | `testDepositBalancePlusOneCent()` |

**Note:** The current deposit implementation does not define a maximum deposit amount. Therefore, the balance-related values above are representative tests, not a documented maximum boundary.

### 3.2 Withdraw – Test Values

Initial balance = 1000.

| Boundary Case | Amount | Expected Result | Test |
|---|---:|---|---|
| Zero amount | 0 | Rejected | `testZeroWithdraw()` |
| Minimum positive amount | 0.01 | Accepted | `testWithdrawSmallPositiveAmount()` |
| Exact balance | 1000 | Accepted | `testWithdrawExactBalance()` |
| Just above balance | 1000.01 | Rejected | `testWithdrawBalancePlusOneCent()` |

### 3.3 Transfer – Test Values

Transfer limit = 500, unless otherwise specified.

| Boundary Case | Amount | Expected Result | Test |
|---|---:|---|---|
| Minimum positive amount | 0.01 | Accepted | `testSmallPositiveTransfer()` |
| Just below transfer limit | 499.99 | Accepted | `testTransferJustBelowLimit()` |
| Exactly at transfer limit | 500 | Accepted | `testTransferExactlyAtLimit()` |
| Just above transfer limit | 500.01 | Rejected | `testTransferJustAboveLimit()` |
| Exact sender balance, with sufficient limit | 1000 | Accepted | `testTransferExactBalance()` |

---

## 4. Important Test Cases

The following test cases demonstrate important positive and negative scenarios.

### BB01 – Negative Deposit

| Field | Description |
|---|---|
| Test ID | BB01 |
| Operation | Deposit |
| Initial Balance | 1000 |
| Account Status | Verified |
| Input Amount | -100 |
| Expected Result | Deposit is rejected |
| Expected Balance | 1000 |
| Test Method | `testBB01NegativeDeposit()` |

### BB02 – Valid Withdrawal

| Field | Description |
|---|---|
| Test ID | BB02 |
| Operation | Withdraw |
| Initial Balance | 1000 |
| Account Status | Verified |
| Input Amount | 50 |
| Expected Result | Withdrawal succeeds |
| Expected Balance | 950 |
| Test Method | `testBB02ValidWithdraw()` |

### BB03 – Overdraft Prevention

| Field | Description |
|---|---|
| Test ID | BB03 |
| Operation | Withdraw |
| Initial Balance | 300 |
| Account Status | Verified |
| Input Amount | 500 |
| Expected Result | Withdrawal is rejected |
| Expected Balance | 300 |
| Test Method | `testBB03OverdraftPrevention()` |

---

## 5. Additional Test Cases

The following additional tests verify transfer restrictions and account balance handling.

| Test Method | Scenario | Expected Result |
|---|---|---|
| `testTransferFromClosedAccount()` | Transfer from Closed sender | Rejected |
| `testTransferFromSuspendedAccount()` | Transfer from Suspended sender | Rejected |
| `testTransferToClosedAccount()` | Transfer to Closed receiver | Rejected |
| `testTransferToNullAccount()` | Transfer to null receiver | Rejected |
| `testTransferExceedsLimit()` | Amount exceeds transfer limit | Rejected |
| `testTransferExceedsBalance()` | Amount exceeds sender balance | Rejected |
| `testTransferJustBelowLimit()` | Amount is 499.99 | Accepted |
| `testTransferExactlyAtLimit()` | Amount is 500 | Accepted |
| `testTransferJustAboveLimit()` | Amount is 500.01 | Rejected |
| `testTransferExactBalance()` | Transfer entire sender balance | Accepted |

---

## 6. Test Execution Summary

The `AccountBlackboxTest` JUnit test class was executed successfully.

| Metric | Result |
|---|---:|
| Total Tests | 33 |
| Passed | 33 |
| Failed | 0 |
| Execution Status | Successful |

All 33 tests passed against the current implementation.

---

## 7. Conclusion

Black-box testing was used to verify the behavior of deposit, withdrawal, and transfer operations.

Equivalence Partitioning covered valid and invalid input classes, while Boundary Value Analysis checked values around important limits.

The tests verified:
- Valid and invalid deposits.
- Withdrawal restrictions and overdraft prevention.
- Transfer limits and balance restrictions.
- Account status restrictions.
- Correct balance updates after successful operations.
- No balance changes after rejected operations.

The test suite completed successfully with 33 passing tests.

**Implementation Note:** The Suspended deposit behavior differs between the current implementation and another team test. This discrepancy is documented without modifying the production code.
