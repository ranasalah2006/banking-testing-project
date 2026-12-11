package banking.tdd;

import banking.creditscore.CreditScoreService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CreditScoreServiceTest {

    private static final String INVALID_MSG =
            "Invalid credit score. Score must be between 300 and 850.";
    private static final String DENIED_MSG =
            "Transaction denied: Credit score below 600 threshold for high-value requests.";

    private final CreditScoreService service = new CreditScoreService();

    // ---- Rule 1: account status ----

    @Test void tdd01_closedAccount_rejected() {
        assertFalse(service.approveTransaction(700, 100, "Closed"));
    }

    @Test void tdd02_suspendedAccount_rejected() {
        assertFalse(service.approveTransaction(700, 100, "Suspended"));
    }

    @Test void tdd03_closedAccountWithInvalidScore_rejectedNoException() {
        assertFalse(service.approveTransaction(200, 100, "Closed"));
    }

    // ---- Rule 2: score range ----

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

    // ---- Rule 3: low-value (500 or less) ----

    @Test void tdd08_amount500_lowestScore_approved() {
        assertTrue(service.approveTransaction(300, 500.00, "Verified"));
    }

    @Test void tdd09_smallAmount_midScore_approved() {
        assertTrue(service.approveTransaction(450, 100, "Verified"));
    }

    // ---- Rule 3: high-value (above 500) ----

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