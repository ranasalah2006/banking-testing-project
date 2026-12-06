package bank.state;

import bank.Account;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Owner: Member 2 | TODO: state transition matrix tests (ST01...) */
class AccountStateTransitionTest {
    @Test
    void placeholder() {
        Account a = new Account(100, "Verified");
        assertTrue(a.deposit(50));
        assertEquals(150, a.getBalance(), 0.001);
    }
}
