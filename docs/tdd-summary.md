# TDD Summary: Client Credit Score Check

## 1. Goal
Simulate adding a new feature, "Client Credit Score Check", using Test-Driven Development. Before a transaction is approved, the system checks the client's account status, credit score, and amount, following the rules in the project guide (Section 7).

## 2. Rules (from the project guide)
1. Account status Closed or Suspended: reject (`false`), regardless of credit score.
2. Credit score below 300 or above 850: throw `IllegalArgumentException` with the message "Invalid credit score. Score must be between 300 and 850."
3. Amount of 500.00 or less: approve (`true`).
4. Amount above 500.00 and score of 600 or more: approve (`true`).
5. Amount above 500.00 and score below 600: reject (`false`) with the message "Transaction denied: Credit score below 600 threshold for high-value requests."

## 3. My approach
I wrote the tests from the rules first, using equivalence partitioning and boundary values (299/300, 850/851, 500.00/500.01, 599/600). I then followed Red, Green, Refactor. See `tdd-test-plan.md` for the test table and `tdd-expected-behavior.md` for the rules in detail.

## 4. Tests (written first, never changed)

```java
class CreditScoreServiceTest {

    private static final String INVALID_MSG =
            "Invalid credit score. Score must be between 300 and 850.";
    private static final String DENIED_MSG =
            "Transaction denied: Credit score below 600 threshold for high-value requests.";

    private final CreditScoreService service = new CreditScoreService();

    @Test void tdd01_closedAccount_rejected() {
        assertFalse(service.approveTransaction(700, 100, "Closed"));
    }
    @Test void tdd02_suspendedAccount_rejected() {
        assertFalse(service.approveTransaction(700, 100, "Suspended"));
    }
    @Test void tdd03_closedAccountWithInvalidScore_rejectedNoException() {
        assertFalse(service.approveTransaction(200, 100, "Closed"));
    }
    @Test void tdd04_score299_throwsWithMessage() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.approveTransaction(299, 100, "Verified"));
        assertEquals(INVALID_MSG, ex.getMessage());
    }
    @Test void tdd05_score851_throwsWithMessage() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> service.approveTransaction(851, 100, "Verified"));
        assertEquals(INVALID_MSG, ex.getMessage());
    }
    @Test void tdd06_score300_isValid() {
        assertTrue(service.approveTransaction(300, 100, "Verified"));
    }
    @Test void tdd07_score850_isValid() {
        assertTrue(service.approveTransaction(850, 100, "Verified"));
    }
    @Test void tdd08_amount500_lowestScore_approved() {
        assertTrue(service.approveTransaction(300, 500.00, "Verified"));
    }
    @Test void tdd09_smallAmount_midScore_approved() {
        assertTrue(service.approveTransaction(450, 100, "Verified"));
    }
    @Test void tdd10_amountJustAbove500_score600_approved() {
        assertTrue(service.approveTransaction(600, 500.01, "Verified"));
    }
    @Test void tdd11_amountJustAbove500_score599_deniedWithMessage() {
        assertFalse(service.approveTransaction(599, 500.01, "Verified"));
        assertEquals(DENIED_MSG, service.getLastMessage());
    }
    @Test void tdd12_largeAmount_highScore_approved() {
        assertTrue(service.approveTransaction(750, 5000, "Verified"));
    }
    @Test void tdd13_largeAmount_lowScore_denied() {
        assertFalse(service.approveTransaction(400, 1000, "Verified"));
    }
}
```

## 5. Step 1: Red (stub, tests fail)
The class existed only as a stub that does nothing, so every test failed. This proves the tests really check behavior.

```java
public class CreditScoreService {

    public boolean approveTransaction(int creditScore, double amount, String accountStatus) {
        throw new UnsupportedOperationException("Not implemented yet (TDD stub)");
    }

    public String getLastMessage() {
        return null; // stub
    }
}
```

Result: **13 tests failed.**

![Red](tdd-evidence/red.png)

## 6. Step 2: Green (simplest code that passes)

```java
public class CreditScoreService {

    private String lastMessage;

    public boolean approveTransaction(int creditScore, double amount, String accountStatus) {
        lastMessage = null;

        if (accountStatus.equals("Closed") || accountStatus.equals("Suspended")) {
            return false;
        }
        if (creditScore < 300 || creditScore > 850) {
            throw new IllegalArgumentException(
                "Invalid credit score. Score must be between 300 and 850.");
        }
        if (amount <= 500.0) {
            return true;
        }
        if (creditScore >= 600) {
            return true;
        }
        lastMessage = "Transaction denied: Credit score below 600 threshold for high-value requests.";
        return false;
    }

    public String getLastMessage() {
        return lastMessage;
    }
}
```

Result: **13 tests passed.**

![Green](tdd-evidence/green.png)

## 7. Step 3: Refactor (same behavior, cleaner code)
I replaced the magic numbers and repeated messages with named constants, merged the two "return true" checks into one condition, and moved the Closed/Suspended check into a helper method.

```java
public class CreditScoreService {

    private static final int MIN_SCORE = 300;
    private static final int MAX_SCORE = 850;
    private static final double HIGH_VALUE_AMOUNT = 500.0;
    private static final int HIGH_VALUE_MIN_SCORE = 600;

    private static final String INVALID_SCORE_MSG =
            "Invalid credit score. Score must be between 300 and 850.";
    private static final String DENIED_MSG =
            "Transaction denied: Credit score below 600 threshold for high-value requests.";

    private String lastMessage;

    public boolean approveTransaction(int creditScore, double amount, String accountStatus) {
        lastMessage = null;

        if (isBlocked(accountStatus)) {
            return false;
        }
        if (creditScore < MIN_SCORE || creditScore > MAX_SCORE) {
            throw new IllegalArgumentException(INVALID_SCORE_MSG);
        }
        if (amount <= HIGH_VALUE_AMOUNT || creditScore >= HIGH_VALUE_MIN_SCORE) {
            return true;
        }
        lastMessage = DENIED_MSG;
        return false;
    }

    public String getLastMessage() {
        return lastMessage;
    }

    private boolean isBlocked(String accountStatus) {
        return accountStatus.equals("Closed") || accountStatus.equals("Suspended");
    }
}
```

Result: **13 tests still passed.**

![Refactor](tdd-evidence/refactor.png)

## 8. Thought process and key learning points
- **Tests first made me read the rules carefully.** Turning each rule into a test forced me to decide exactly what should happen at the edges, such as a score of 599 versus 600.
- **The order of the rules matters.** Test TDD03 (a Closed account with an invalid score) checks that the account status is evaluated before the score range, as the guide says "regardless of credit score".
- **Red proves the tests are real.** Seeing all 13 tests fail against the stub showed that they can detect missing behavior.
- **Refactoring is safe with tests.** After cleaning the code, rerunning the tests proved nothing broke.
- **Some details were not defined.** The guide does not name the method, say how the denial message is returned, or define Unverified accounts. I chose `approveTransaction` and `getLastMessage()` myself and listed these as assumptions in `tdd-expected-behavior.md`.
- **The requirements changed during the work.** I first wrote the feature from my own rules, then the TA sent the exact rules, so I redid the Red, Green, Refactor cycle. This showed me why TDD starts from clear requirements.