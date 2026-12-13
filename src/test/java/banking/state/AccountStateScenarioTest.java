package banking.state;
import banking.Account;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class AccountStateScenarioTest {
    @Test
    void completeAccountLifecycleScenario() {

        // 1. Client registers
        Account account =
            new Account("ACC-1001", 1000, "Unverified");

        assertEquals("Unverified", account.getStatus());

        // 2. Admin verifies account
        account.updateStatus("Verify");

        assertEquals("Verified", account.getStatus());

        // 3. Client deposits money
        assertTrue(account.deposit(200));

        assertEquals(1200, account.getBalance(), 0.001);

        // 4. Client withdraws money
        assertTrue(account.withdraw(100));

        assertEquals(1100, account.getBalance(), 0.001);

        // 5. Suspicious activity occurs
        account.updateStatus("Violation");

        assertEquals("Suspended", account.getStatus());

        // 6. Suspended account attempts withdrawal
        assertFalse(account.withdraw(100));

        assertEquals(1100, account.getBalance(), 0.001);

        // 7. Suspended account attempts transfer
        Account target =
            new Account("ACC-1002", 500, "Verified");

        assertFalse(account.transfer(target, 100, 1000));

        assertEquals(1100, account.getBalance(), 0.001);
        assertEquals(500, target.getBalance(), 0.001);

        // 8. Client submits appeal and it is approved
        account.updateStatus("Appeal");

        assertEquals("Verified", account.getStatus());

        // 9. Client can withdraw again
        assertTrue(account.withdraw(100));

        assertEquals(1000, account.getBalance(), 0.001);
    }


    @Test
    void closedAccountRemainsClosedAndCannotTransact() {

        Account account =
            new Account("ACC-1001", 1000, "Verified");

        // Admin closes the account
        account.updateStatus("AdminAction");

        assertEquals("Closed", account.getStatus());

        // Transactions must be blocked
        assertFalse(account.deposit(100));
        assertFalse(account.withdraw(100));

        // Account remains unchanged
        assertEquals(1000, account.getBalance(), 0.001);

        // Attempt illegal transitions
        account.updateStatus("Verify");
        account.updateStatus("Violation");
        account.updateStatus("Appeal");

        assertEquals("Closed", account.getStatus());
    }
}
