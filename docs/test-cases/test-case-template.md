# All Test Cases - Banking System Testing Project

Test IDs are unique across the whole project. "Result" is the outcome of the last run.
| Name | Technique | IDs | Count |
|---|---|---|---|
| Rana | Black-box | BB01-BB29 | 29 |
| Rana | White-box | WB01-WB08 | 8 |
| Rana | Mutation | MT01-MT09 | 9 |
| Fatema | State-based | ST01-ST17, SA01-SA11, SS01-SS02 | 30 |
| Fatema | UI | UI01-UI24 | 24 |
| Sarah | TDD (Client Credit Score Check) | TDD01-TDD13 | 13 |
| Sarah | Integration | ITS01-ITS07, ITM01-ITM09, IT01-IT13 | 29 |

## Rana - Black-box, White-box, Mutation

### Black-box (29 test cases, 29/29 passed)

| ID | Description | Precondition | Input | Expected | Actual | Pass/Fail |
|---|---|---|---|---|---|---|
| BB01 | Negative Deposit | - | Deposit = -100 | Reject | As expected | Pass |
| BB02 | Valid Withdraw | - | Balance = 1000, Withdraw = 50 | Accept, balance = 950 | As expected | Pass |
| BB03 | Overdraft Prevention | - | Balance = 300, Withdraw = 500 | Reject | As expected | Pass |
| BB04 | Valid Deposit | - | Balance = 1000, Deposit = 500 | Accept, balance = 1500 | As expected | Pass |
| BB05 | Zero Deposit | - | Deposit = 0 | Reject | As expected | Pass |
| BB06 | Deposit to Closed Account | - | Status = Closed | Reject | As expected | Pass |
| BB07 | Deposit to Suspended Account | - | Status = Suspended | Accept | As expected | Pass |
| BB08 | Small Positive Deposit | - | Deposit = 0.01 | Accept | As expected | Pass |
| BB09 | Deposit Equal to Balance | - | Deposit = 1000 | Accept | As expected | Pass |
| BB10 | Deposit Greater than Balance | - | Deposit = 1000.01 | Accept | As expected | Pass |
| BB11 | Valid Withdraw | - | Balance = 1000, Withdraw = 500 | Accept, balance = 500 | As expected | Pass |
| BB12 | Zero Withdraw | - | Withdraw = 0 | Reject | As expected | Pass |
| BB13 | Negative Withdraw | - | Withdraw = -100 | Reject | As expected | Pass |
| BB14 | Withdraw from Closed Account | - | Status = Closed | Reject | As expected | Pass |
| BB15 | Withdraw from Suspended Account | - | Status = Suspended | Reject | As expected | Pass |
| BB16 | Withdraw More Than Balance | - | Balance = 1000, Withdraw = 1500 | Reject | As expected | Pass |
| BB17 | Small Positive Withdraw | - | Withdraw = 0.01 | Accept | As expected | Pass |
| BB18 | Withdraw Exact Balance | - | Balance = 1000, Withdraw = 1000 | Accept, balance = 0 | As expected | Pass |
| BB19 | Withdraw Slightly Above Balance | - | Withdraw = 1000.01 | Reject | As expected | Pass |
| BB20 | Valid Transfer | - | Transfer = 300, Limit = 500 | Accept | As expected | Pass |
| BB21 | Transfer Exceeds Limit | - | Transfer = 600, Limit = 500 | Reject | As expected | Pass |
| BB22 | Transfer Exceeds Balance | - | Balance = 1000, Transfer = 1200 | Reject | As expected | Pass |
| BB23 | Transfer from Closed Account | - | Sender = Closed | Reject | As expected | Pass |
| BB24 | Transfer from Suspended Account | - | Sender = Suspended | Reject | As expected | Pass |
| BB25 | Transfer to Closed Account | - | Receiver = Closed | Reject | As expected | Pass |
| BB26 | Transfer to Null Account | - | Receiver = null | Reject | As expected | Pass |
| BB27 | Zero Transfer | - | Transfer = 0 | Reject | As expected | Pass |
| BB28 | Negative Transfer | - | Transfer = -100 | Reject | As expected | Pass |
| BB29 | Transfer Exactly at Limit | - | Transfer = 500, Limit = 500 | Accept | As expected | Pass |

### White-box (8 test cases, 8/8 passed)

| ID | Description | Precondition | Input | Expected | Actual | Pass/Fail |
|---|---|---|---|---|---|---|
| WB01 | Deposit to Closed Account | - | Status = Closed, amount = 50 | Reject | As expected | Pass |
| WB02 | Deposit with Zero Amount | - | Status = Verified, amount = 0 | Reject | As expected | Pass |
| WB03 | Valid Deposit | - | Status = Verified, amount = 50 | Accept, balance = 150 | As expected | Pass |
| WB04 | Withdraw from Closed Account | - | Status = Closed, amount = 50 | Reject | As expected | Pass |
| WB05 | Withdraw from Suspended Account | - | Status = Suspended, amount = 50 | Reject | As expected | Pass |
| WB06 | Withdraw with Zero Amount | - | Status = Verified, amount = 0 | Reject | As expected | Pass |
| WB07 | Withdraw More Than Balance | - | Balance = 100, amount = 150 | Reject | As expected | Pass |
| WB08 | Valid Withdraw | - | Balance = 100, amount = 50 | Accept, balance = 50 | As expected | Pass |

### Mutation (9 test cases, 9/9 passed on the original code)

| ID | Description | Precondition | Input | Expected | Actual | Pass/Fail |
|---|---|---|---|---|---|---|
| MT01 | Valid Deposit and Withdraw | - | Deposit 500 then Withdraw 300 | Both accepted | As expected | Pass |
| MT02 | Zero Deposit | - | Deposit = 0 | Reject | As expected | Pass |
| MT03 | Negative Deposit | - | Deposit = -100 | Reject | As expected | Pass |
| MT04 | Overdraft Withdrawal | - | Balance = 1000, Withdraw = 1500 | Reject | As expected | Pass |
| MT05 | Withdraw from Suspended Account | - | Status = Suspended | Reject | As expected | Pass |
| MT06 | Deposit into Closed Account | - | Status = Closed | Reject | As expected | Pass |
| MT07 | Withdraw from Closed Account | - | Status = Closed | Reject | As expected | Pass |
| MT08 | Withdraw Exact Balance | - | Balance = 1000, Withdraw = 1000 | Accept, balance = 0 | As expected | Pass |
| MT09 | Balance After Multiple Operations | - | Deposit 200, Withdraw 300, then Withdraw 1000 | Final balance = 900 | As expected | Pass |

Mutation testing result: all 6 mutants (M1 to M6) were manually killed, a manual mutation score of 100%.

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