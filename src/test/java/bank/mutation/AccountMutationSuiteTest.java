package bank.mutation;

import bank.Account;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/** Owner: Member 1 | TODO: Task 1 suite: 7 required cases + balance checks */
class AccountMutationSuiteTest {
    @Test
    void placeholder() {
        Account a = new Account(100, "Verified");
        assertTrue(a.deposit(50));
        assertEquals(150, a.getBalance(), 0.001);
    }
}
