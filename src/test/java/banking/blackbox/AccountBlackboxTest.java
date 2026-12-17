
package banking.blackbox;

import banking.Account;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AccountBlackboxTest {

    // ==========================================
    // PART 1: DEPOSIT - EQUIVALENCE PARTITIONING
    // ==========================================

    // EP: Valid positive deposit
    @Test
    public void testValidDeposit() {
        Account account = new Account("12345", 1000, "Verified");

        assertTrue(account.deposit(500));
        assertEquals(1500, account.getBalance(), 0.001);
    }

    // BB01: Negative deposit must be rejected
    @Test
    public void testBB01NegativeDeposit() {
        Account account = new Account("12345", 1000, "Verified");

        assertFalse(account.deposit(-100));
        assertEquals(1000, account.getBalance(), 0.001);
    }

    // EP: Zero deposit
    @Test
    public void testZeroDeposit() {
        Account account = new Account("12345", 1000, "Verified");

        assertFalse(account.deposit(0));
        assertEquals(1000, account.getBalance(), 0.001);
    }

    // EP: Deposit into Closed account
    @Test
    public void testDepositToClosedAccount() {
        Account account = new Account("12345", 1000, "Closed");

        assertFalse(account.deposit(500));
        assertEquals(1000, account.getBalance(), 0.001);
    }

    // EP: Deposit into Suspended account
    // Current implementation allows this.
    // Check the difference with the View-only requirement.
    @Test
    public void testDepositToSuspendedAccount() {
        Account account = new Account("12345", 1000, "Suspended");

        assertTrue(account.deposit(100));
        assertEquals(1100, account.getBalance(), 0.001);
    }

    // ==========================================
    // PART 2: DEPOSIT - BOUNDARY VALUE ANALYSIS
    // ==========================================

    // BVA: Smallest positive amount
    @Test
    public void testSmallPositiveDeposit() {
        Account account = new Account("12345", 1000, "Verified");

        assertTrue(account.deposit(0.01));
        assertEquals(1000.01, account.getBalance(), 0.001);
    }

    // BVA: Deposit amount equal to balance
    @Test
    public void testDepositEqualToBalance() {
        Account account = new Account("12345", 1000, "Verified");

        assertTrue(account.deposit(1000));
        assertEquals(2000, account.getBalance(), 0.001);
    }

    // BVA: Deposit amount slightly greater than balance
    @Test
    public void testDepositBalancePlusOneCent() {
        Account account = new Account("12345", 1000, "Verified");

        assertTrue(account.deposit(1000.01));
        assertEquals(2000.01, account.getBalance(), 0.001);
    }

    // ==========================================
    // PART 3: WITHDRAW - EQUIVALENCE PARTITIONING
    // ==========================================

    // EP: Valid withdrawal
    @Test
    public void testValidWithdraw() {
        Account account = new Account("12345", 1000, "Verified");

        assertTrue(account.withdraw(500));
        assertEquals(500, account.getBalance(), 0.001);
    }

    // BB02: Valid withdrawal when balance is sufficient
    @Test
    public void testBB02ValidWithdraw() {
        Account account = new Account("12345", 1000, "Verified");

        assertTrue(account.withdraw(50));
        assertEquals(950, account.getBalance(), 0.001);
    }

    // EP: Zero withdrawal
    @Test
    public void testZeroWithdraw() {
        Account account = new Account("12345", 1000, "Verified");

        assertFalse(account.withdraw(0));
        assertEquals(1000, account.getBalance(), 0.001);
    }

    // EP: Negative withdrawal
    @Test
    public void testNegativeWithdraw() {
        Account account = new Account("12345", 1000, "Verified");

        assertFalse(account.withdraw(-100));
        assertEquals(1000, account.getBalance(), 0.001);
    }

    // EP: Withdrawal from Closed account
    @Test
    public void testWithdrawFromClosedAccount() {
        Account account = new Account("12345", 1000, "Closed");

        assertFalse(account.withdraw(100));
        assertEquals(1000, account.getBalance(), 0.001);
    }

    // EP: Withdrawal from Suspended account
    @Test
    public void testWithdrawFromSuspendedAccount() {
        Account account = new Account("12345", 1000, "Suspended");

        assertFalse(account.withdraw(100));
        assertEquals(1000, account.getBalance(), 0.001);
    }

    // EP: Withdrawal greater than available balance
    @Test
    public void testWithdrawMoreThanBalance() {
        Account account = new Account("12345", 1000, "Verified");

        assertFalse(account.withdraw(1500));
        assertEquals(1000, account.getBalance(), 0.001);
    }

    // ==========================================
    // PART 4: WITHDRAW - BOUNDARY VALUE ANALYSIS
    // ==========================================

    // BVA: Smallest positive amount (0.01)
    @Test
    public void testWithdrawSmallPositiveAmount() {
        Account account = new Account("12345", 1000, "Verified");

        assertTrue(account.withdraw(0.01));
        assertEquals(999.99, account.getBalance(), 0.001);
    }

    // BVA: Amount exactly equal to balance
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

    // BVA: Amount slightly greater than balance
    @Test
    public void testWithdrawBalancePlusOneCent() {
        Account account = new Account("12345", 1000, "Verified");

        assertFalse(account.withdraw(1000.01));
        assertEquals(1000, account.getBalance(), 0.001);
    }

    // ==========================================
    // PART 5: TRANSFER - EQUIVALENCE PARTITIONING
    // ==========================================

    // EP: Valid transfer within the transfer limit
    @Test
    public void testValidTransfer() {
        Account sender = new Account("11111", 1000, "Verified");
        Account receiver = new Account("22222", 500, "Verified");

        assertTrue(sender.transfer(receiver, 300, 500));
        assertEquals(700, sender.getBalance(), 0.001);
        assertEquals(800, receiver.getBalance(), 0.001);
    }

    // EP: Transfer amount exceeds transfer limit
    @Test
    public void testTransferExceedsLimit() {
        Account sender = new Account("11111", 1000, "Verified");
        Account receiver = new Account("22222", 500, "Verified");

        assertFalse(sender.transfer(receiver, 600, 500));
        assertEquals(1000, sender.getBalance(), 0.001);
        assertEquals(500, receiver.getBalance(), 0.001);
    }

    // EP: Transfer amount exceeds sender balance
    @Test
    public void testTransferExceedsBalance() {
        Account sender = new Account("11111", 1000, "Verified");
        Account receiver = new Account("22222", 500, "Verified");

        assertFalse(sender.transfer(receiver, 1200, 1500));
        assertEquals(1000, sender.getBalance(), 0.001);
        assertEquals(500, receiver.getBalance(), 0.001);
    }

    // EP: Transfer from Closed account
    @Test
    public void testTransferFromClosedAccount() {
        Account sender = new Account("11111", 1000, "Closed");
        Account receiver = new Account("22222", 500, "Verified");

        assertFalse(sender.transfer(receiver, 100, 500));
        assertEquals(1000, sender.getBalance(), 0.001);
        assertEquals(500, receiver.getBalance(), 0.001);
    }

    // EP: Transfer from Suspended account
    @Test
    public void testTransferFromSuspendedAccount() {
        Account sender = new Account("11111", 1000, "Suspended");
        Account receiver = new Account("22222", 500, "Verified");

        assertFalse(sender.transfer(receiver, 100, 500));
        assertEquals(1000, sender.getBalance(), 0.001);
        assertEquals(500, receiver.getBalance(), 0.001);
    }

    // EP: Transfer to Closed target account
    @Test
    public void testTransferToClosedAccount() {
        Account sender = new Account("11111", 1000, "Verified");
        Account receiver = new Account("22222", 500, "Closed");

        assertFalse(sender.transfer(receiver, 100, 500));
        assertEquals(1000, sender.getBalance(), 0.001);
        assertEquals(500, receiver.getBalance(), 0.001);
    }

    // EP: Null target account
    @Test
    public void testTransferToNullAccount() {
        Account sender = new Account("11111", 1000, "Verified");

        assertFalse(sender.transfer(null, 100, 500));
        assertEquals(1000, sender.getBalance(), 0.001);
    }

    // EP: Zero transfer amount
    @Test
    public void testZeroTransfer() {
        Account sender = new Account("11111", 1000, "Verified");
        Account receiver = new Account("22222", 500, "Verified");

        assertFalse(sender.transfer(receiver, 0, 500));
        assertEquals(1000, sender.getBalance(), 0.001);
        assertEquals(500, receiver.getBalance(), 0.001);
    }

    // EP: Negative transfer amount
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

    // BVA: Transfer amount exactly equal to transfer limit
    @Test
    public void testTransferExactlyAtLimit() {
        Account sender = new Account("11111", 1000, "Verified");
        Account receiver = new Account("22222", 500, "Verified");

        assertTrue(sender.transfer(receiver, 500, 500));
        assertEquals(500, sender.getBalance(), 0.001);
        assertEquals(1000, receiver.getBalance(), 0.001);
    }
}
