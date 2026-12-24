# Member 1 – White-box Testing Documentation

## 1. Introduction

White-box testing examines the internal structure and control flow of the program.

This section focuses on the following methods in the `Account` class:

- `deposit()`
- `withdraw()`

The objective is to test the different decision outcomes and achieve full branch coverage for the identified decisions.

## 2. Code Logic Under Test

### 2.1 deposit()

The method checks:

1. Whether the account status is Closed.
2. Whether the deposit amount is zero or negative.
3. If both conditions are false, the amount is added to the balance.

Simplified logic:

```java
if (status.equals("Closed") || amount <= 0)
    return false;

balance += amount;
return true;
```

### 2.2 withdraw()

The method checks:

1. Whether the account status is Closed.
2. Whether the account status is Suspended.
3. Whether the amount is zero or negative.
4. Whether the withdrawal amount exceeds the available balance.

Simplified logic:

```java
if (status.equals("Closed") ||
    status.equals("Suspended") || amount <= 0)
    return false;

if (amount > balance)
    return false;

balance -= amount;
return true;
```

## 3. Control Flow Graph (CFG)

A Control Flow Graph represents the possible execution paths through a method.

### 3.1 deposit() CFG

```mermaid
flowchart TD
    A([Start]) --> B{Status Closed?}
    B -->|Yes| C[Return false]
    B -->|No| D{Amount <= 0?}
    D -->|Yes| C
    D -->|No| E[Add amount to balance]
    E --> F[Return true]
    C --> G([End])
    F --> G
```

### 3.2 withdraw() CFG

```mermaid
flowchart TD
    A([Start]) --> B{Status Closed?}
    B -->|Yes| C[Return false]
    B -->|No| D{Status Suspended?}
    D -->|Yes| C
    D -->|No| E{Amount <= 0?}
    E -->|Yes| C
    E -->|No| F{Amount > Balance?}
    F -->|Yes| C
    F -->|No| G[Subtract amount from balance]
    G --> H[Return true]
    C --> I([End])
    H --> I
```

## 4. Decision Paths

### 4.1 deposit()

| Path | Conditions | Result | Test |
|---|---|---|---|
| D1 | Status is Closed | Rejected | WB01 |
| D2 | Status is not Closed, amount = 0 | Rejected | WB02 |
| D3 | Status is not Closed, amount < 0 | Rejected | WB03 |
| D4 | Status is not Closed, amount > 0 | Accepted | WB04 |

### 4.2 withdraw()

| Path | Conditions | Result | Test |
|---|---|---|---|
| W1 | Status is Closed | Rejected | WB05 |
| W2 | Status is Suspended | Rejected | WB06 |
| W3 | Valid status, amount = 0 | Rejected | WB07 |
| W4 | Valid status, amount < 0 | Rejected | WB08 |
| W5 | Valid status, amount > balance | Rejected | WB09 |
| W6 | Valid status, positive amount less than balance | Accepted | WB10 |
| W7 | Valid status, amount exactly equals balance | Accepted | WB11 |

## 5. Branch Coverage Analysis

Branch coverage measures whether every decision outcome (True and False) has been executed at least once.

### 5.1 deposit() Branch Coverage

| Decision | True Branch Test | False Branch Test |
|---|---|---|
| Status is Closed | WB01 | WB02, WB03, WB04 |
| Amount <= 0 | WB02, WB03 | WB04 |

### 5.2 withdraw() Branch Coverage

| Decision | True Branch Test | False Branch Test |
|---|---|---|
| Status is Closed | WB05 | WB06, WB07, WB08, WB09, WB10, WB11 |
| Status is Suspended | WB06 | WB07, WB08, WB09, WB10, WB11 |
| Amount <= 0 | WB07, WB08 | WB09, WB10, WB11 |
| Amount > balance | WB09 | WB10, WB11 |

The tests exercise both outcomes of each listed decision.

## 6. Test Cases and Coverage Annotations

| Test ID | Test Method | Input / Condition | Expected Result |
|---|---|---|---|
| WB01 | `testDepositClosedAccount()` | Closed, deposit 50 | Rejected |
| WB02 | `testDepositZeroAmount()` | Verified, deposit 0 | Rejected |
| WB03 | `testDepositNegativeAmount()` | Verified, deposit -50 | Rejected |
| WB04 | `testDepositValidAmount()` | Verified, deposit 50 | Accepted |
| WB05 | `testWithdrawClosedAccount()` | Closed, withdraw 50 | Rejected |
| WB06 | `testWithdrawSuspendedAccount()` | Suspended, withdraw 50 | Rejected |
| WB07 | `testWithdrawZeroAmount()` | Verified, withdraw 0 | Rejected |
| WB08 | `testWithdrawNegativeAmount()` | Verified, withdraw -50 | Rejected |
| WB09 | `testWithdrawMoreThanBalance()` | Balance 100, withdraw 150 | Rejected |
| WB10 | `testWithdrawValidAmount()` | Balance 100, withdraw 50 | Accepted |
| WB11 | `testWithdrawExactBalance()` | Balance 100, withdraw 100 | Accepted |

## 7. Test Execution Results

The JUnit test class `AccountBranchCoverageTest` contains 11 test cases.

| Metric | Result |
|---|---:|
| Total Tests | 11 |
| Test Cases | WB01–WB11 |
| Execution Status | To be confirmed by the latest test run |

The test design covers both outcomes of the identified decisions in `deposit()` and `withdraw()`.

## 8. Conclusion

White-box testing was applied to the deposit and withdrawal methods.

Control Flow Graphs were created to represent the program decisions and possible execution paths.

The test suite includes:

- Closed and Suspended account checks.
- Zero and negative amount validation.
- Valid deposits and withdrawals.
- Insufficient balance and overdraft prevention.
- Withdrawal of the exact available balance.
- Successful balance updates.

The test design targets full branch coverage for the identified decisions in both methods.
