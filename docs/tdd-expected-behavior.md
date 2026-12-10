# TDD Expected Behavior: Client Credit Score Check

Method: `CreditScoreService.approveTransaction(int creditScore, double amount, String accountStatus)`
Returns `true` if the transaction is approved, `false` if it is rejected.
The last rejection reason can be read with `getLastMessage()`.

## Rules (checked in this order)

| Step | Condition | Expected behavior |
|---|---|---|
| 1 | Account status is Closed or Suspended | Returns `false` immediately, regardless of credit score |
| 2 | Credit score is below 300 or above 850 | Throws `IllegalArgumentException` with the message "Invalid credit score. Score must be between 300 and 850." |
| 3 | Amount is 500.00 or less | Returns `true` |
| 4 | Amount is above 500.00 and score is 600 or more | Returns `true` |
| 5 | Amount is above 500.00 and score is below 600 | Returns `false`, and `getLastMessage()` returns "Transaction denied: Credit score below 600 threshold for high-value requests." |

## Examples

- `approveTransaction(700, 100, "Closed")` returns `false`
- `approveTransaction(299, 100, "Verified")` throws `IllegalArgumentException`
- `approveTransaction(300, 500.00, "Verified")` returns `true` (low-value, lowest valid score)
- `approveTransaction(600, 500.01, "Verified")` returns `true` (high-value, score on the threshold)
- `approveTransaction(599, 500.01, "Verified")` returns `false` with the denial message

## Assumptions
- A Closed or Suspended account is checked before the score, so an invalid score on a blocked account returns `false` and does not throw. This follows the order of the rules in the project guide.
- The method name `approveTransaction` and the `getLastMessage()` method are our own design choices, since the guide does not name them.
- Rules for an Unverified account are not defined in the guide, so they are not tested.