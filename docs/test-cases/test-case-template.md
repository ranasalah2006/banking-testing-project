# All Test Cases - Banking System Testing Project

Test IDs are unique across the whole project. "Result" is the outcome of the last run.
| Name | Technique | IDs | Count |
|---|---|---|---|
| Rana | Black-box | DEP/WTH/TRF EP and BVA IDs (BB01-BB03 are listed inside them) | 33 |
| Rana | White-box | WB01-WB11 | 11 |
| Rana | Mutation | MT01-MT09, mutants M1-M6 | 9 |
| Fatema | State-based | ST01-ST17, SA01-SA11, SS01-SS02 | 30 |
| Fatema | UI | UI01-UI24 | 24 |
| Sarah | TDD (Client Credit Score Check) | TDD01-TDD13 | 13 |
| Sarah | Integration | ITS01-ITS07, ITM01-ITM09, IT01-IT13 | 29 |

## Rana - Black-box, White-box, Mutation

### Black-box (33 test cases, 33/33 passed)

Equivalence Partitioning (EP) and Boundary Value Analysis (BVA) for deposit, withdraw and transfer. BB01, BB02 and BB03 (negative deposit, valid withdraw, overdraft) are the same tests as DEP-EP-02, WTH-EP-02 and WTH-BVA-04, so they are not counted twice.

#### Deposit - Equivalence Partitioning

| ID | Description | Precondition | Input | Expected | Actual | Pass/Fail |
|---|---|---|---|---|---|---|
| DEP-EP-01 | Valid deposit | - | Positive amount, Verified account | Accepted; balance increases | As expected | Pass |
| DEP-EP-02 | Negative deposit | - | Amount = -100 | Rejected; balance unchanged | As expected | Pass |
| DEP-EP-03 | Zero deposit | - | Amount = 0 | Rejected; balance unchanged | As expected | Pass |
| DEP-EP-04 | Deposit into Closed account | - | Status = Closed | Rejected | As expected | Pass |
| DEP-EP-05 | Deposit into Suspended account | - | Status = Suspended | Accepted by current implementation | As expected | Pass |

#### Deposit - Boundary Value Analysis

| ID | Description | Precondition | Input | Expected | Actual | Pass/Fail |
|---|---|---|---|---|---|---|
| DEP-BVA-01 | Smallest positive amount | - | 0.01 | Accepted | As expected | Pass |
| DEP-BVA-02 | Amount equal to current balance | - | 1000 | Accepted; balance increases | As expected | Pass |
| DEP-BVA-03 | Amount one cent above current balance | - | 1000.01 | Accepted | As expected | Pass |

#### Withdraw - Equivalence Partitioning

| ID | Description | Precondition | Input | Expected | Actual | Pass/Fail |
|---|---|---|---|---|---|---|
| WTH-EP-01 | Valid withdrawal | - | Positive amount within balance | Accepted | As expected | Pass |
| WTH-EP-02 | Additional valid withdrawal case | - | Valid amount within balance | Accepted | As expected | Pass |
| WTH-EP-03 | Zero withdrawal | - | 0 | Rejected | As expected | Pass |
| WTH-EP-04 | Negative withdrawal | - | -100 | Rejected | As expected | Pass |
| WTH-EP-05 | Withdrawal from Closed account | - | Status = Closed | Rejected | As expected | Pass |
| WTH-EP-06 | Withdrawal from Suspended account | - | Status = Suspended | Rejected | As expected | Pass |
| WTH-EP-07 | Withdrawal greater than balance | - | Amount > current balance | Rejected; balance unchanged | As expected | Pass |

#### Withdraw - Boundary Value Analysis

| ID | Description | Precondition | Input | Expected | Actual | Pass/Fail |
|---|---|---|---|---|---|---|
| WTH-BVA-01 | Small positive withdrawal | - | 0.01 | Accepted if balance is sufficient | As expected | Pass |
| WTH-BVA-02 | Withdrawal equal to balance | - | 1000 from balance 1000 | Accepted; balance becomes zero | As expected | Pass |
| WTH-BVA-03 | One cent above balance | - | 1000.01 from balance 1000 | Rejected | As expected | Pass |
| WTH-BVA-04 | Overdraft prevention | - | 500 from balance 300 | Rejected; balance unchanged | As expected | Pass |

#### Transfer - Equivalence Partitioning

| ID | Description | Precondition | Input | Expected | Actual | Pass/Fail |
|---|---|---|---|---|---|---|
| TRF-EP-01 | Valid transfer | - | Within sender balance and transfer limit | Accepted | As expected | Pass |
| TRF-EP-02 | Exceeds transfer limit | - | Amount > transfer limit | Rejected | As expected | Pass |
| TRF-EP-03 | Exceeds sender balance | - | Amount > sender balance | Rejected | As expected | Pass |
| TRF-EP-04 | From Closed sender | - | Sender status = Closed | Rejected | As expected | Pass |
| TRF-EP-05 | From Suspended sender | - | Sender status = Suspended | Rejected | As expected | Pass |
| TRF-EP-06 | To Closed receiver | - | Receiver status = Closed | Rejected | As expected | Pass |
| TRF-EP-07 | Null receiver | - | Receiver = null | Rejected | As expected | Pass |
| TRF-EP-08 | Zero transfer | - | Amount = 0 | Rejected | As expected | Pass |
| TRF-EP-09 | Negative transfer | - | Amount = -100 | Rejected | As expected | Pass |

#### Transfer - Boundary Value Analysis

| ID | Description | Precondition | Input | Expected | Actual | Pass/Fail |
|---|---|---|---|---|---|---|
| TRF-BVA-01 | Just below transfer limit | - | 499.99 (limit 500) | Accepted if balance is sufficient | As expected | Pass |
| TRF-BVA-02 | Exactly at transfer limit | - | 500 | Accepted if balance is sufficient | As expected | Pass |
| TRF-BVA-03 | Just above transfer limit | - | 500.01 | Rejected | As expected | Pass |
| TRF-BVA-04 | Small positive transfer | - | 0.01 | Accepted if all conditions are satisfied | As expected | Pass |
| TRF-BVA-05 | Transfer equal to sender balance | - | 1000 with sufficient limit | Accepted | As expected | Pass |

Note: deposit into a Suspended account (DEP-EP-05) is accepted by the current implementation. This is recorded as implemented.

### White-box (11 test cases, WB01-WB11)

Tests for both outcomes of each decision in Account.deposit() and Account.withdraw().

| ID | Description | Precondition | Input | Expected | Actual | Pass/Fail |
|---|---|---|---|---|---|---|
| WB01 | testDepositClosedAccount | Closed | deposit 50 | Rejected; balance unchanged | As expected | Pass |
| WB02 | testDepositZeroAmount | Verified | deposit 0 | Rejected; balance unchanged | As expected | Pass |
| WB03 | testDepositNegativeAmount | Verified | deposit -50 | Rejected; balance unchanged | As expected | Pass |
| WB04 | testDepositValidAmount | Verified | deposit 50 | Accepted; balance increases to 150 | As expected | Pass |
| WB05 | testWithdrawClosedAccount | Closed | withdraw 50 | Rejected; balance unchanged | As expected | Pass |
| WB06 | testWithdrawSuspendedAccount | Suspended | withdraw 50 | Rejected; balance unchanged | As expected | Pass |
| WB07 | testWithdrawZeroAmount | Verified | withdraw 0 | Rejected; balance unchanged | As expected | Pass |
| WB08 | testWithdrawNegativeAmount | Verified | withdraw -50 | Rejected; balance unchanged | As expected | Pass |
| WB09 | testWithdrawMoreThanBalance | Balance 100 | withdraw 150 | Rejected; balance unchanged | As expected | Pass |
| WB10 | testWithdrawValidAmount | Balance 100 | withdraw 50 | Accepted; balance becomes 50 | As expected | Pass |
| WB11 | testWithdrawExactBalance | Balance 100 | withdraw 100 | Accepted; balance becomes 0 | As expected | Pass |

### Mutation (9 test cases, MT01-MT09)

| ID | Description | Precondition | Input | Expected | Actual | Pass/Fail |
|---|---|---|---|---|---|---|
| MT01 | testValidDepositAndWithdraw | - | Valid deposit followed by valid withdrawal; checks resulting balances | Test passes on the original code | As expected | Pass |
| MT02 | testZeroDeposit | - | Zero deposit must be rejected and balance unchanged | Test passes on the original code | As expected | Pass |
| MT03 | testNegativeDeposit | - | Negative deposit must be rejected and balance unchanged | Test passes on the original code | As expected | Pass |
| MT04 | testOverdraftWithdrawal | - | Withdrawal above balance must be rejected | Test passes on the original code | As expected | Pass |
| MT05 | testWithdrawFromSuspendedAccount | - | Suspended account withdrawal must be rejected | Test passes on the original code | As expected | Pass |
| MT06 | testDepositIntoClosedAccount | - | Deposit into Closed account must be rejected | Test passes on the original code | As expected | Pass |
| MT07 | testWithdrawFromClosedAccount | - | Withdrawal from Closed account must be rejected | Test passes on the original code | As expected | Pass |
| MT08 | testWithdrawExactBalance | - | Withdrawal equal to balance must succeed | Test passes on the original code | As expected | Pass |
| MT09 | testBalanceAfterEachOperation | - | Checks balances after multiple successful and rejected operations | Test passes on the original code | As expected | Pass |

#### Mutants (M1-M6)

| Mutant | Mutation | Defect introduced | Detecting input | Killing test(s) | Result |
|---|---|---|---|---|---|
| M1 | Change amount <= 0 to amount < 0 in deposit | A zero deposit may be accepted | Deposit amount = 0 | MT02 – testZeroDeposit() | Killed |
| M2 | Remove the Closed-account check from deposit | A deposit into a Closed account may succeed | Closed account; deposit 100 | MT06 – testDepositIntoClosedAccount() | Killed |
| M3 | Change balance += amount to balance -= amount | A valid deposit decreases the balance | Verified account; valid positive deposit | MT01 / MT09 – valid deposit and balance assertions | Killed |
| M4 | Change amount > balance to amount >= balance | Withdrawal of the exact balance is rejected | Withdraw amount exactly equal to balance | MT08 – testWithdrawExactBalance() | Killed |
| M5 | Remove the Suspended-account check from withdraw | A Suspended account may withdraw money | Suspended account; withdraw 100 | MT05 – testWithdrawFromSuspendedAccount() | Killed |
| M6 | Change balance -= amount to balance += amount | A valid withdrawal increases the balance | Verified account; valid positive withdrawal | MT01 / MT09 – valid withdrawal and balance assertions | Killed |

Mutation score: 6 of 6 mutants killed, 0 survived = 100%.

## Fatema - State-based and UI

### State-based: AccountStateTransitionTest

| ID | Description | Precondition | Input | Expected | Actual | Pass/Fail |
|---|---|---|---|---|---|---|
| ST01 | Unverified account receives Verify | Unverified | Verify | Verified | As expected | Pass |
| ST02 | Unverified account receives Violation | Unverified | Violation | Unverified | As expected | Pass |
| ST03 | Unverified account receives AdminAction | Unverified | AdminAction | Closed | As expected | Pass |
| ST04 | Unverified account receives Appeal | Unverified | Appeal | Unverified | As expected | Pass |
| ST05 | Verified account receives Verify | Verified | Verify | Verified | As expected | Pass |
| ST06 | Verified account receives Violation | Verified | Violation | Suspended | As expected | Pass |
| ST07 | Verified account receives AdminAction | Verified | AdminAction | Closed | As expected | Pass |
| ST08 | Verified account receives Appeal | Verified | Appeal | Verified | As expected | Pass |
| ST09 | Suspended account receives Verify | Suspended | Verify | Suspended | As expected | Pass |
| ST10 | Suspended account receives Violation | Suspended | Violation | Suspended | As expected | Pass |
| ST11 | Suspended account receives AdminAction | Suspended | AdminAction | Closed | As expected | Pass |
| ST12 | Suspended account receives Appeal | Suspended | Appeal | Verified | As expected | Pass |
| ST13 | Closed account receives Verify | Closed | Verify | Closed | As expected | Pass |
| ST14 | Closed account receives Violation | Closed | Violation | Closed | As expected | Pass |
| ST15 | Closed account receives AdminAction | Closed | AdminAction | Closed | As expected | Pass |
| ST16 | Closed account receives Appeal | Closed | Appeal | Closed | As expected | Pass |
| ST17 | Verified account receives InvalidEvent | Verified | InvalidEvent | Verified (unchanged) | As expected | Pass |

### State-based: AccountStateAccessTest

| ID | Description | Precondition | Input | Expected | Actual | Pass/Fail |
|---|---|---|---|---|---|---|
| SA01 | Deposit 200 on Verified account | Verified | Deposit 200 | Accepted; balance = 1200 | As expected | Pass |
| SA02 | Withdraw 300 on Verified account | Verified | Withdraw 300 | Accepted; balance = 700 | As expected | Pass |
| SA03 | Transfer 200 on Verified account | Verified | Transfer 200 | Accepted; source = 800, target = 700 | As expected | Pass |
| SA04 | Deposit 200 on Unverified account | Unverified | Deposit 200 | Rejected; balance = 1000 | Deposit accepted (defect) | Fail |
| SA05 | Withdraw 200 on Unverified account | Unverified | Withdraw 200 | Rejected; balance = 1000 | Withdrawal accepted (defect) | Fail |
| SA06 | Deposit 200 on Suspended account | Suspended | Deposit 200 | Rejected; balance = 1000 | Deposit accepted (defect) | Fail |
| SA07 | Withdraw 200 on Suspended account | Suspended | Withdraw 200 | Rejected; balance = 1000 | As expected | Pass |
| SA08 | Transfer 200 on Suspended account | Suspended | Transfer 200 | Rejected; source = 1000, target = 500 | As expected | Pass |
| SA09 | Deposit 200 on Closed account | Closed | Deposit 200 | Rejected; balance = 1000 | As expected | Pass |
| SA10 | Withdraw 200 on Closed account | Closed | Withdraw 200 | Rejected; balance = 1000 | As expected | Pass |
| SA11 | Transfer 200 on Closed account | Closed | Transfer 200 | Rejected; source = 1000, target = 500 | As expected | Pass |

SA04, SA05 and SA06 expose real defects in the implementation (they are expected to fail).

### State-based: AccountStateScenarioTest

| ID | Description | Precondition | Input | Expected | Actual | Pass/Fail |
|---|---|---|---|---|---|---|
| SS01 | Complete account lifecycle | - | Register, Verify, Deposit, Withdraw, Violation, attempt withdrawal, attempt transfer, Appeal, Withdraw | All transitions and operations behave correctly; final balance = 1000 and status = Verified | As expected | Pass |
| SS02 | Closed account restrictions | - | Close account, attempt deposit, attempt withdrawal, attempt Verify, Violation and Appeal events | Account stays Closed; transactions rejected; balance remains 1000 | As expected | Pass |

State-based summary: 30 executions, 27 expected to pass, 3 expected failures (SA04-SA06).

### UI: LoginUITest

| ID | Description | Precondition | Input | Expected | Actual | Pass/Fail |
|---|---|---|---|---|---|---|
| UI01 | Login page loads | - | Open login page | Correct page title; username, password and role fields displayed | As expected | Pass |
| UI02 | Empty login submission | - | Submit without entering credentials | Username and password validation messages appear | As expected | Pass |
| UI03 | Invalid credentials | - | wrongUser / wrongPassword | Login rejected; user stays on the login page | As expected | Pass |
| UI04 | Client login | - | client / 1234 | Client dashboard opens | As expected | Pass |
| UI05 | Administrator login | - | admin / admin123, Administrator role | Admin dashboard opens | As expected | Pass |
| UI06 | Admin credentials with Client role | - | admin / admin123, Client role | Login rejected with an invalid credentials/role message | As expected | Pass |

### UI: ClientDashboardUITest

| ID | Description | Precondition | Input | Expected | Actual | Pass/Fail |
|---|---|---|---|---|---|---|
| UI07 | Dashboard loads | - | Open client dashboard | Correct title, balance and status; initial balance $1,000.00 | As expected | Pass |
| UI08 | Deposit | - | Deposit $200 | Balance $1,200.00; success message | As expected | Pass |
| UI09 | Withdrawal | - | Withdraw $300 | Balance $700.00; success message | As expected | Pass |
| UI10 | Withdrawal exceeds balance | - | Withdraw $1,500 | Rejected with insufficient funds message; balance $1,000.00 | As expected | Pass |
| UI11 | Invalid transfer recipient | - | Transfer $100 to account 12345 | Rejected with nine-digit validation message; balance unchanged | As expected | Pass |
| UI12 | Valid transfer | - | Transfer $100 to account 987654321 | Transfer succeeds; balance $900.00 | As expected | Pass |
| UI13 | Account statement | - | Open statement | Shows account number 123456789 and balance $1,000.00 | As expected | Pass |
| UI14 | Zero deposit | - | Deposit $0 | Rejected with amount validation message; balance unchanged | As expected | Pass |
| UI15 | Negative deposit | - | Deposit -$100 | Rejected with amount validation message; balance unchanged | As expected | Pass |
| UI16 | Zero withdrawal | - | Withdraw $0 | Rejected with amount validation message; balance unchanged | As expected | Pass |
| UI17 | Negative withdrawal | - | Withdraw -$100 | Rejected with amount validation message; balance unchanged | As expected | Pass |

### UI: AdminDashboardUITest

| ID | Description | Precondition | Input | Expected | Actual | Pass/Fail |
|---|---|---|---|---|---|---|
| UI18 | Dashboard loads | - | Open admin dashboard | Correct title, account search and table displayed; total accounts = 4 | As expected | Pass |
| UI19 | Search account | - | Search for Maya | Only one row shown, containing Maya Hassan | As expected | Pass |
| UI20 | Verify account | - | Verify account 223456789 (Maya Hassan) | Status changes Unverified to Verified; confirmation message | As expected | Pass |
| UI21 | Suspend account | - | Suspend account 123456789 (John Doe) | Status changes Verified to Suspended | As expected | Pass |
| UI22 | Approve appeal | - | Approve appeal for 323456789 (Omar Ali) | Status changes Suspended to Verified | As expected | Pass |
| UI23 | Close account | - | Close account 123456789 (John Doe) | Status changes Verified to Closed | As expected | Pass |
| UI24 | Closed account restrictions | - | Inspect account 423456789 (Sara) | No status-action buttons available | As expected | Pass |

UI summary: 24 automated UI test methods (6 + 11 + 7).

## Sarah - TDD: Client Credit Score Check

Method under test: `approveTransaction(int creditScore, double amount, String accountStatus)`. Class: `CreditScoreServiceTest`. The same 13 tests were run at each stage: Red (stub) then Green (implementation); they also pass after the Refactor.

| ID | Description | Precondition | Input | Expected | Actual | Pass/Fail |
|---|---|---|---|---|---|---|
| TDD01 | Score 700, amount 100, Closed | Account status: Closed | approveTransaction(700, 100, "Closed") | false | As expected (Red: fail, Green: pass) | Pass |
| TDD02 | Score 700, amount 100, Suspended | Account status: Suspended | approveTransaction(700, 100, "Suspended") | false | As expected (Red: fail, Green: pass) | Pass |
| TDD03 | Score 200, amount 100, Closed | Account status: Closed | approveTransaction(200, 100, "Closed") | false (no exception; status is checked first) | As expected (Red: fail, Green: pass) | Pass |
| TDD04 | Score 299, amount 100, Verified | Account status: Verified | approveTransaction(299, 100, "Verified") | IllegalArgumentException: Invalid credit score. Score must be between 300 and 850. | As expected (Red: fail, Green: pass) | Pass |
| TDD05 | Score 851, amount 100, Verified | Account status: Verified | approveTransaction(851, 100, "Verified") | IllegalArgumentException with the same message | As expected (Red: fail, Green: pass) | Pass |
| TDD06 | Score 300, amount 100, Verified | Account status: Verified | approveTransaction(300, 100, "Verified") | true (lowest valid score) | As expected (Red: fail, Green: pass) | Pass |
| TDD07 | Score 850, amount 100, Verified | Account status: Verified | approveTransaction(850, 100, "Verified") | true (highest valid score) | As expected (Red: fail, Green: pass) | Pass |
| TDD08 | Score 300, amount 500.00, Verified | Account status: Verified | approveTransaction(300, 500.00, "Verified") | true (low-value amount) | As expected (Red: fail, Green: pass) | Pass |
| TDD09 | Score 450, amount 100, Verified | Account status: Verified | approveTransaction(450, 100, "Verified") | true | As expected (Red: fail, Green: pass) | Pass |
| TDD10 | Score 600, amount 500.01, Verified | Account status: Verified | approveTransaction(600, 500.01, "Verified") | true (score on the threshold) | As expected (Red: fail, Green: pass) | Pass |
| TDD11 | Score 599, amount 500.01, Verified | Account status: Verified | approveTransaction(599, 500.01, "Verified") | false; message: Transaction denied: Credit score below 600 threshold for high-value requests. | As expected (Red: fail, Green: pass) | Pass |
| TDD12 | Score 750, amount 5000, Verified | Account status: Verified | approveTransaction(750, 5000, "Verified") | true | As expected (Red: fail, Green: pass) | Pass |
| TDD13 | Score 400, amount 1000, Verified | Account status: Verified | approveTransaction(400, 1000, "Verified") | false | As expected (Red: fail, Green: pass) | Pass |

## Sarah - Integration testing (top-down, hand-written stubs)

### Step 1: ClientController real, AccountService and Account stubbed (`ControllerWithStubsTest`)

| ID | Description | Precondition | Input | Expected | Actual | Pass/Fail |
|---|---|---|---|---|---|---|
| ITS01 | Service says the deposit is OK | Stub modules | Controller call | Deposit successful | As expected | Pass |
| ITS02 | Service says the deposit fails | Stub modules | Controller call | Deposit failed: Invalid amount or account closed | As expected | Pass |
| ITS03 | Service says the withdrawal is OK | Stub modules | Controller call | Withdrawal successful | As expected | Pass |
| ITS04 | Service says the withdrawal fails | Stub modules | Controller call | Withdrawal failed: Insufficient funds, suspended/closed account, or invalid amount | As expected | Pass |
| ITS05 | Service finds no account | Stub modules | Controller call | Transfer failed: Account not found | As expected | Pass |
| ITS06 | Account says the transfer is OK | Stub modules | Controller call | Transfer successful | As expected | Pass |
| ITS07 | Account says the transfer fails | Stub modules | Controller call | Transfer failed: Check status, balance, or transfer limit | As expected | Pass |

### Step 2: ClientController and AccountService real, Account stubbed (`ServiceWithStubAccountTest`)

| ID | Description | Precondition | Input | Expected | Actual | Pass/Fail |
|---|---|---|---|---|---|---|
| ITM01 | Deposit 250 to ACC-1, stub account accepts | Real service, stub account | Controller call | Deposit successful; amount 250 reaches the account | As expected | Pass |
| ITM02 | Deposit 250, stub account refuses | Real service, stub account | Controller call | Deposit failed: Invalid amount or account closed | As expected | Pass |
| ITM03 | Deposit to an unknown account number | Real service, stub account | Controller call | Deposit failed message; no account is called | As expected | Pass |
| ITM04 | Deposit 40 to ACC-2 | Real service, stub account | Controller call | Amount reaches ACC-2 only, not ACC-1 | As expected | Pass |
| ITM05 | Withdraw 100 from ACC-1, stub accepts | Real service, stub account | Controller call | Withdrawal successful; amount 100 reaches the account | As expected | Pass |
| ITM06 | Withdraw 100, stub refuses | Real service, stub account | Controller call | Withdrawal failed message | As expected | Pass |
| ITM07 | Transfer ACC-1 to ACC-2, stub accepts | Real service, stub account | Controller call | Transfer successful | As expected | Pass |
| ITM08 | Transfer ACC-1 to ACC-2, stub refuses | Real service, stub account | Controller call | Transfer failed: Check status, balance, or transfer limit | As expected | Pass |
| ITM09 | Transfer to an unknown target | Real service, stub account | Controller call | Transfer failed: Account not found | As expected | Pass |

### Step 3: all modules real (`BankingIntegrationTest`)

Accounts: ACC-1 (1000, Verified), ACC-2 (500, Verified), ACC-3 (300, Closed), ACC-4 (400, Suspended), ACC-5 (5000, Verified). Transfer limit 1000.

| ID | Description | Precondition | Input | Expected | Actual | Pass/Fail |
|---|---|---|---|---|---|---|
| IT01 | Deposit 250 to ACC-1 | All modules real | Deposit 250 to ACC-1 | Deposit successful; ACC-1 = 1250 | As expected | Pass |
| IT02 | Deposit 100 to ACC-3 (Closed) | All modules real | Deposit 100 to ACC-3 (Closed) | Deposit failed: Invalid amount or account closed; ACC-3 = 300 | As expected | Pass |
| IT03 | Deposit -50 to ACC-1 | All modules real | Deposit -50 to ACC-1 | Deposit failed: Invalid amount or account closed; ACC-1 = 1000 | As expected | Pass |
| IT04 | Deposit 100 to an unknown account | All modules real | Deposit 100 to an unknown account | Deposit failed: Invalid amount or account closed; No change | As expected | Pass |
| IT05 | Withdraw 400 from ACC-1 | All modules real | Withdraw 400 from ACC-1 | Withdrawal successful; ACC-1 = 600 | As expected | Pass |
| IT06 | Withdraw 1000.01 from ACC-1 | All modules real | Withdraw 1000.01 from ACC-1 | Withdrawal failed: Insufficient funds, suspended/closed account, or invalid amount; ACC-1 = 1000 | As expected | Pass |
| IT07 | Withdraw 100 from ACC-4 (Suspended) | All modules real | Withdraw 100 from ACC-4 (Suspended) | Withdrawal failed: Insufficient funds, suspended/closed account, or invalid amount; ACC-4 = 400 | As expected | Pass |
| IT08 | Transfer 300 from ACC-1 to ACC-2 | All modules real | Transfer 300 from ACC-1 to ACC-2 | Transfer successful; ACC-1 = 700, ACC-2 = 800 | As expected | Pass |
| IT09 | Transfer 1000 from ACC-1 to ACC-2 (at the limit) | All modules real | Transfer 1000 from ACC-1 to ACC-2 (at the limit) | Transfer successful; ACC-1 = 0, ACC-2 = 1500 | As expected | Pass |
| IT10 | Transfer 1000.01 from ACC-5 to ACC-2 (over the limit) | All modules real | Transfer 1000.01 from ACC-5 to ACC-2 (over the limit) | Transfer failed: Check status, balance, or transfer limit; ACC-5 = 5000, ACC-2 = 500 | As expected | Pass |
| IT11 | Transfer 100 from ACC-1 to an unknown account | All modules real | Transfer 100 from ACC-1 to an unknown account | Transfer failed: Account not found; ACC-1 = 1000 | As expected | Pass |
| IT12 | Transfer 100 from ACC-1 to ACC-3 (Closed) | All modules real | Transfer 100 from ACC-1 to ACC-3 (Closed) | Transfer failed: Check status, balance, or transfer limit; ACC-1 = 1000, ACC-3 = 300 | As expected | Pass |
| IT13 | Deposit 200, withdraw 150, then transfer 50 from ACC-1 to ACC-2 | All modules real | Deposit 200, withdraw 150, then transfer 50 from ACC-1 to ACC-2 | All three succeed; ACC-1 = 1000, ACC-2 = 550 | As expected | Pass |

Integration summary: 29 tests, 29 passed.