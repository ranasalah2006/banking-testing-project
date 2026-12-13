package banking.whitebox;

import banking.Account;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Owner: Member 1 | TODO: 100% branch coverage tests (WB01...) */
class AccountBranchCoverageTest {
    @Test
    void placeholder() {
        Account a = new Account("100",100, "Verified");
        assertTrue(a.deposit(50));
        assertEquals(150, a.getBalance(), 0.001);
    }
}
