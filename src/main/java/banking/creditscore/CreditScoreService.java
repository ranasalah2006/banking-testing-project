package banking.creditscore;

/*
 * ===================== TDD STAGE 1: RED (stub) =====================
 * The class only existed as an empty stub, so all 13 tests failed.
 *
 * public class CreditScoreService {
 *     public boolean approveTransaction(int creditScore, double amount, String accountStatus) {
 *         throw new UnsupportedOperationException("Not implemented yet (TDD stub)");
 *     }
 *     public String getLastMessage() {
 *         return null; // stub
 *     }
 * }
 */

/*
 * ===================== TDD STAGE 2: GREEN (simplest code) =====================
 * The simplest code that made all 13 tests pass.
 *
 * public class CreditScoreService {
 *     private String lastMessage;
 *
 *     public boolean approveTransaction(int creditScore, double amount, String accountStatus) {
 *         lastMessage = null;
 *         if (accountStatus.equals("Closed") || accountStatus.equals("Suspended")) {
 *             return false;
 *         }
 *         if (creditScore < 300 || creditScore > 850) {
 *             throw new IllegalArgumentException(
 *                 "Invalid credit score. Score must be between 300 and 850.");
 *         }
 *         if (amount <= 500.0) {
 *             return true;
 *         }
 *         if (creditScore >= 600) {
 *             return true;
 *         }
 *         lastMessage =
 *             "Transaction denied: Credit score below 600 threshold for high-value requests.";
 *         return false;
 *     }
 *
 *     public String getLastMessage() {
 *         return lastMessage;
 *     }
 * }
 */

/*
 * ===================== TDD STAGE 3: REFACTOR (the real code below) =====================
 * Same behavior as Green, but cleaner: named constants and a helper method (isBlocked).
 * The same 13 tests still pass.
 */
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