
package banking.mutation;

import banking.Account;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AccountMutationSuiteTest {

    // MT01: Valid deposit and valid withdrawal
    @Test
    void testValidDepositAndWithdraw() {
        Account a = new Account("100", 1000, "Verified");

        assertTrue(a.deposit(500));
        assertEquals(1500, a.getBalance(), 0.001);

        assertTrue(a.withdraw(300));
        assertEquals(1200, a.getBalance(), 0.001);
    }

    // MT02: Zero deposit
    @Test
    void testZeroDeposit() {
        Account a = new Account("100", 1000, "Verified");

        assertFalse(a.deposit(0));
        assertEquals(1000, a.getBalance(), 0.001);
    }

    // MT03: Negative deposit
    @Test
    void testNegativeDeposit() {
        Account a = new Account("100", 1000, "Verified");

        assertFalse(a.deposit(-100));
        assertEquals(1000, a.getBalance(), 0.001);
    }

    // MT04: Withdrawal greater than balance
    @Test
    void testOverdraftWithdrawal() {
        Account a = new Account("100", 1000, "Verified");

        assertFalse(a.withdraw(1500));
        assertEquals(1000, a.getBalance(), 0.001);
    }

    // MT05: Withdrawal from Suspended account
    @Test
    void testWithdrawFromSuspendedAccount() {
        Account a = new Account("100", 1000, "Suspended");

        assertFalse(a.withdraw(100));
        assertEquals(1000, a.getBalance(), 0.001);
    }

    // MT06: Deposit into Closed account
    @Test
    void testDepositIntoClosedAccount() {
        Account a = new Account("100", 1000, "Closed");

        assertFalse(a.deposit(100));
        assertEquals(1000, a.getBalance(), 0.001);
    }

    // MT07: Withdrawal from Closed account
    @Test
    void testWithdrawFromClosedAccount() {
        Account a = new Account("100", 1000, "Closed");

        assertFalse(a.withdraw(100));
        assertEquals(1000, a.getBalance(), 0.001);
    }

    // MT08: Withdrawal equal to available balance
    @Test
    void testWithdrawExactBalance() {
        Account a = new Account("100", 1000, "Verified");

        assertTrue(a.withdraw(1000));
        assertEquals(0, a.getBalance(), 0.001);
    }

    // MT09: Verify balance after multiple operations
    @Test
    void testBalanceAfterEachOperation() {
        Account a = new Account("100", 1000, "Verified");

        assertTrue(a.deposit(200));
        assertEquals(1200, a.getBalance(), 0.001);

        assertTrue(a.withdraw(300));
        assertEquals(900, a.getBalance(), 0.001);

        assertFalse(a.withdraw(1000));
        assertEquals(900, a.getBalance(), 0.001);
    }
}
