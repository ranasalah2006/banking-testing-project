
package banking.blackbox;

import banking.Account;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AccountBlackboxTest {

    // ==========================================
    // PART 1: DEPOSIT - EQUIVALENCE PARTITIONING
    // ==========================================

    @Test
    public void testValidDeposit() {
        Account account = new Account("12345", 1000, "Verified");

        assertTrue(account.deposit(500));
        assertEquals(1500, account.getBalance(), 0.001);
    }

    // BB01: Negative deposit
    @Test
    public void testBB01NegativeDeposit() {
        Account account = new Account("12345", 1000, "Verified");

        assertFalse(account.deposit(-100));
        assertEquals(1000, account.getBalance(), 0.001);
    }

    @Test
    public void testZeroDeposit() {
        Account account = new Account("12345", 1000, "Verified");

        assertFalse(account.deposit(0));
        assertEquals(1000, account.getBalance(), 0.001);
    }

    @Test
    public void testDepositToClosedAccount() {
        Account account = new Account("12345", 1000, "Closed");

        assertFalse(account.deposit(500));
        assertEquals(1000, account.getBalance(), 0.001);
    }

    // Current implementation allows deposits to Suspended accounts.
    @Test
    public void testDepositToSuspendedAccount() {
        Account account = new Account("12345", 1000, "Suspended");

        assertTrue(account.deposit(100));
        assertEquals(1100, account.getBalance(), 0.001);
    }

    // ==========================================
    // PART 2: DEPOSIT - BOUNDARY VALUE ANALYSIS
    // ==========================================

    @Test
    public void testSmallPositiveDeposit() {
        Account account = new Account("12345", 1000, "Verified");

        assertTrue(account.deposit(0.01));
        assertEquals(1000.01, account.getBalance(), 0.001);
    }

    @Test
    public void testDepositEqualToBalance() {
        Account account = new Account("12345", 1000, "Verified");

        assertTrue(account.deposit(1000));
        assertEquals(2000, account.getBalance(), 0.001);
    }

    @Test
    public void testDepositBalancePlusOneCent() {
        Account account = new Account("12345", 1000, "Verified");

        assertTrue(account.deposit(1000.01));
        assertEquals(2000.01, account.getBalance(), 0.001);
    }

    // ==========================================
    // PART 3: WITHDRAW - EQUIVALENCE PARTITIONING
    // ==========================================

    @Test
    public void testValidWithdraw() {
        Account account = new Account("12345", 1000, "Verified");

        assertTrue(account.withdraw(500));
        assertEquals(500, account.getBalance(), 0.001);
    }

    // BB02: Valid withdrawal
    @Test
    public void testBB02ValidWithdraw() {
        Account account = new Account("12345", 1000, "Verified");

        assertTrue(account.withdraw(50));
        assertEquals(950, account.getBalance(), 0.001);
    }

    @Test
    public void testZeroWithdraw() {
        Account account = new Account("12345", 1000, "Verified");

        assertFalse(account.withdraw(0));
        assertEquals(1000, account.getBalance(), 0.001);
    }

    @Test
    public void testNegativeWithdraw() {
        Account account = new Account("12345", 1000, "Verified");

        assertFalse(account.withdraw(-100));
        assertEquals(1000, account.getBalance(), 0.001);
    }

    @Test
    public void testWithdrawFromClosedAccount() {
        Account account = new Account("12345", 1000, "Closed");

        assertFalse(account.withdraw(100));
        assertEquals(1000, account.getBalance(), 0.001);
    }

    @Test
    public void testWithdrawFromSuspendedAccount() {
        Account account = new Account("12345", 1000, "Suspended");

        assertFalse(account.withdraw(100));
        assertEquals(1000, account.getBalance(), 0.001);
    }

    @Test
    public void testWithdrawMoreThanBalance() {
        Account account = new Account("12345", 1000, "Verified");

        assertFalse(account.withdraw(1500));
        assertEquals(1000, account.getBalance(), 0.001);
    }

    // ==========================================
    // PART 4: WITHDRAW - BOUNDARY VALUE ANALYSIS
    // ==========================================

    @Test
    public void testWithdrawSmallPositiveAmount() {
        Account account = new Account("12345", 1000, "Verified");

        assertTrue(account.withdraw(0.01));
        assertEquals(999.99, account.getBalance(), 0.001);
    }

    @Test
    public void testWithdrawExactBalance() {
        Account account = new Account("12345", 1000, "Verified");

        assertTrue(account.withdraw(1000));
        assertEquals(0, account.getBalance(), 0.001);
    }

    // BB03: Overdraft prevention
    @Test
    public void testBB03OverdraftPrevention() {
        Account account = new Account("12345", 300, "Verified");

        assertFalse(account.withdraw(500));
        assertEquals(300, account.getBalance(), 0.001);
    }

    @Test
    public void testWithdrawBalancePlusOneCent() {
        Account account = new Account("12345", 1000, "Verified");

        assertFalse(account.withdraw(1000.01));
        assertEquals(1000, account.getBalance(), 0.001);
    }

    // ==========================================
    // PART 5: TRANSFER - EQUIVALENCE PARTITIONING
    // ==========================================

    @Test
    public void testValidTransfer() {
        Account sender = new Account("11111", 1000, "Verified");
        Account receiver = new Account("22222", 500, "Verified");

        assertTrue(sender.transfer(receiver, 300, 500));
        assertEquals(700, sender.getBalance(), 0.001);
        assertEquals(800, receiver.getBalance(), 0.001);
    }

    @Test
    public void testTransferExceedsLimit() {
        Account sender = new Account("11111", 1000, "Verified");
        Account receiver = new Account("22222", 500, "Verified");

        assertFalse(sender.transfer(receiver, 600, 500));
        assertEquals(1000, sender.getBalance(), 0.001);
        assertEquals(500, receiver.getBalance(), 0.001);
    }

    @Test
    public void testTransferExceedsBalance() {
        Account sender = new Account("11111", 1000, "Verified");
        Account receiver = new Account("22222", 500, "Verified");

        assertFalse(sender.transfer(receiver, 1200, 1500));
        assertEquals(1000, sender.getBalance(), 0.001);
        assertEquals(500, receiver.getBalance(), 0.001);
    }

    @Test
    public void testTransferFromClosedAccount() {
        Account sender = new Account("11111", 1000, "Closed");
        Account receiver = new Account("22222", 500, "Verified");

        assertFalse(sender.transfer(receiver, 100, 500));
        assertEquals(1000, sender.getBalance(), 0.001);
        assertEquals(500, receiver.getBalance(), 0.001);
    }

    @Test
    public void testTransferFromSuspendedAccount() {
        Account sender = new Account("11111", 1000, "Suspended");
        Account receiver = new Account("22222", 500, "Verified");

        assertFalse(sender.transfer(receiver, 100, 500));
        assertEquals(1000, sender.getBalance(), 0.001);
        assertEquals(500, receiver.getBalance(), 0.001);
    }

    @Test
    public void testTransferToClosedAccount() {
        Account sender = new Account("11111", 1000, "Verified");
        Account receiver = new Account("22222", 500, "Closed");

        assertFalse(sender.transfer(receiver, 100, 500));
        assertEquals(1000, sender.getBalance(), 0.001);
        assertEquals(500, receiver.getBalance(), 0.001);
    }

    @Test
    public void testTransferToNullAccount() {
        Account sender = new Account("11111", 1000, "Verified");

        assertFalse(sender.transfer(null, 100, 500));
        assertEquals(1000, sender.getBalance(), 0.001);
    }

    @Test
    public void testZeroTransfer() {
        Account sender = new Account("11111", 1000, "Verified");
        Account receiver = new Account("22222", 500, "Verified");

        assertFalse(sender.transfer(receiver, 0, 500));
        assertEquals(1000, sender.getBalance(), 0.001);
        assertEquals(500, receiver.getBalance(), 0.001);
    }

    @Test
    public void testNegativeTransfer() {
        Account sender = new Account("11111", 1000, "Verified");
        Account receiver = new Account("22222", 500, "Verified");

        assertFalse(sender.transfer(receiver, -100, 500));
        assertEquals(1000, sender.getBalance(), 0.001);
        assertEquals(500, receiver.getBalance(), 0.001);
    }

    // ==========================================
    // PART 6: TRANSFER - BOUNDARY VALUE ANALYSIS
    // ==========================================

    // Amount just below transfer limit
    @Test
    public void testTransferJustBelowLimit() {
        Account sender = new Account("11111", 1000, "Verified");
        Account receiver = new Account("22222", 500, "Verified");

        assertTrue(sender.transfer(receiver, 499.99, 500));
        assertEquals(500.01, sender.getBalance(), 0.001);
        assertEquals(999.99, receiver.getBalance(), 0.001);
    }

    // Amount exactly equal to transfer limit
    @Test
    public void testTransferExactlyAtLimit() {
        Account sender = new Account("11111", 1000, "Verified");
        Account receiver = new Account("22222", 500, "Verified");

        assertTrue(sender.transfer(receiver, 500, 500));
        assertEquals(500, sender.getBalance(), 0.001);
        assertEquals(1000, receiver.getBalance(), 0.001);
    }

    // Amount just above transfer limit
    @Test
    public void testTransferJustAboveLimit() {
        Account sender = new Account("11111", 1000, "Verified");
        Account receiver = new Account("22222", 500, "Verified");

        assertFalse(sender.transfer(receiver, 500.01, 500));
        assertEquals(1000, sender.getBalance(), 0.001);
        assertEquals(500, receiver.getBalance(), 0.001);
    }

    // Smallest positive transfer amount
    @Test
    public void testSmallPositiveTransfer() {
        Account sender = new Account("11111", 1000, "Verified");
        Account receiver = new Account("22222", 500, "Verified");

        assertTrue(sender.transfer(receiver, 0.01, 500));
        assertEquals(999.99, sender.getBalance(), 0.001);
        assertEquals(500.01, receiver.getBalance(), 0.001);
    }

    // Transfer equal to sender's balance when limit allows it
    @Test
    public void testTransferExactBalance() {
        Account sender = new Account("11111", 1000, "Verified");
        Account receiver = new Account("22222", 500, "Verified");

        assertTrue(sender.transfer(receiver, 1000, 1000));
        assertEquals(0, sender.getBalance(), 0.001);
        assertEquals(1500, receiver.getBalance(), 0.001);
    }
}
