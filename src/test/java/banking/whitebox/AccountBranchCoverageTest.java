
package banking.whitebox;

import banking.Account;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AccountBranchCoverageTest {

    // ==========================================
    // PART 1: DEPOSIT BRANCH COVERAGE
    // ==========================================

    // WB01: Closed account
    @Test
    void testDepositClosedAccount() {
        Account a = new Account("100", 100, "Closed");

        assertFalse(a.deposit(50));
        assertEquals(100, a.getBalance(), 0.001);
    }

    // WB02: Zero amount
    @Test
    void testDepositZeroAmount() {
        Account a = new Account("100", 100, "Verified");

        assertFalse(a.deposit(0));
        assertEquals(100, a.getBalance(), 0.001);
    }

    // WB03: Negative amount
    @Test
    void testDepositNegativeAmount() {
        Account a = new Account("100", 100, "Verified");

        assertFalse(a.deposit(-50));
        assertEquals(100, a.getBalance(), 0.001);
    }

    // WB04: Valid deposit
    @Test
    void testDepositValidAmount() {
        Account a = new Account("100", 100, "Verified");

        assertTrue(a.deposit(50));
        assertEquals(150, a.getBalance(), 0.001);
    }

    // ==========================================
    // PART 2: WITHDRAW BRANCH COVERAGE
    // ==========================================

    // WB05: Closed account
    @Test
    void testWithdrawClosedAccount() {
        Account a = new Account("100", 100, "Closed");

        assertFalse(a.withdraw(50));
        assertEquals(100, a.getBalance(), 0.001);
    }

    // WB06: Suspended account
    @Test
    void testWithdrawSuspendedAccount() {
        Account a = new Account("100", 100, "Suspended");

        assertFalse(a.withdraw(50));
        assertEquals(100, a.getBalance(), 0.001);
    }

    // WB07: Zero amount
    @Test
    void testWithdrawZeroAmount() {
        Account a = new Account("100", 100, "Verified");

        assertFalse(a.withdraw(0));
        assertEquals(100, a.getBalance(), 0.001);
    }

    // WB08: Negative amount
    @Test
    void testWithdrawNegativeAmount() {
        Account a = new Account("100", 100, "Verified");

        assertFalse(a.withdraw(-50));
        assertEquals(100, a.getBalance(), 0.001);
    }

    // WB09: Amount greater than balance
    @Test
    void testWithdrawMoreThanBalance() {
        Account a = new Account("100", 100, "Verified");

        assertFalse(a.withdraw(150));
        assertEquals(100, a.getBalance(), 0.001);
    }

    // WB10: Valid withdrawal
    @Test
    void testWithdrawValidAmount() {
        Account a = new Account("100", 100, "Verified");

        assertTrue(a.withdraw(50));
        assertEquals(50, a.getBalance(), 0.001);
    }

    // WB11: Withdraw exact balance
    // Detects mutation: amount > balance changed to amount >= balance
    @Test
    void testWithdrawExactBalance() {
        Account a = new Account("100", 100, "Verified");

        assertTrue(a.withdraw(100));
        assertEquals(0, a.getBalance(), 0.001);
    }
}
