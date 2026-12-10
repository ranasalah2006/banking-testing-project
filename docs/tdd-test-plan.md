# TDD Test Plan: Client Credit Score Check

## Objective
Before a high-value withdrawal, transfer, or loan request is approved, the system checks the client's credit score. Tests are written before the implementation (TDD).

## Scope
- In scope: `CreditScoreService.approveTransaction(int creditScore, double amount, String accountStatus)` and `getLastMessage()`
- Out of scope: fetching scores from a credit bureau, UI, changes to `Account`

## Approach
- Unit tests with JUnit 5 in `src/test/java/bank/tdd/CreditScoreServiceTest.java`
- Equivalence partitioning and boundary value analysis
- Red -> Green -> Refactor

## Equivalence Classes

| Class | Condition | Expected |
|---|---|---|
| Blocked account | Status is Closed or Suspended (any score, any amount) | false |
| Invalid score low | Score below 300 | IllegalArgumentException |
| Invalid score high | Score above 850 | IllegalArgumentException |
| Low-value amount | Amount 500.00 or less, valid score, Verified | true |
| High-value, good score | Amount above 500.00, score 600 or more | true |
| High-value, low score | Amount above 500.00, score below 600 | false + denial message |

## Boundary Values
- Score: 299, 300, 599, 600, 850, 851
- Amount: 500.00, 500.01

## Test Cases

| ID | Score | Amount | Status | Expected | Red | Green |
|---|---|---|---|---|---|---|
| TDD01 | 700 | 100 | Closed | false | Fail | Pass |
| TDD02 | 700 | 100 | Suspended | false | Fail | Pass |
| TDD03 | 200 | 100 | Closed | false (no exception) | Fail | Pass |
| TDD04 | 299 | 100 | Verified | IllegalArgumentException + message | Fail | Pass |
| TDD05 | 851 | 100 | Verified | IllegalArgumentException + message | Fail | Pass |
| TDD06 | 300 | 100 | Verified | true | Fail | Pass |
| TDD07 | 850 | 100 | Verified | true | Fail | Pass |
| TDD08 | 300 | 500.00 | Verified | true | Fail | Pass |
| TDD09 | 450 | 100 | Verified | true | Fail | Pass |
| TDD10 | 600 | 500.01 | Verified | true | Fail | Pass |
| TDD11 | 599 | 500.01 | Verified | false + denial message | Fail | Pass |
| TDD12 | 750 | 5000 | Verified | true | Fail | Pass |
| TDD13 | 400 | 1000 | Verified | false | Fail | Pass |

## Entry / Exit Criteria
- Entry: the stub compiles, the tests compile, and all 13 fail (Red).
- Exit: all 13 pass (Green), and the refactor is done with the tests still passing.