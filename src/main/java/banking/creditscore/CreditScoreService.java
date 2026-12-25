package banking.creditscore;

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