
package banking.state;

import banking.Account;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AccountStateAccessTest {

    // VERIFIED ACCOUNT

    @Test
    void verifiedAccountCanDeposit() {

        Account account =
            new Account("ACC-1001", 1000, "Verified");

        boolean result = account.deposit(200);

        assertTrue(result);
        assertEquals(1200, account.getBalance(), 0.001);
    }

    @Test
    void verifiedAccountCanWithdraw() {

        Account account =
            new Account("ACC-1001", 1000, "Verified");

        boolean result = account.withdraw(300);

        assertTrue(result);
        assertEquals(700, account.getBalance(), 0.001);
    }

    @Test
    void verifiedAccountCanTransfer() {

        Account source =
            new Account("ACC-1001", 1000, "Verified");

        Account target =
            new Account("ACC-1002", 500, "Verified");

        boolean result = source.transfer(target, 200, 1000);

        assertTrue(result);
        assertEquals(800, source.getBalance(), 0.001);
        assertEquals(700, target.getBalance(), 0.001);
    }


    // UNVERIFIED ACCOUNT

    @Test
    void unverifiedAccountCannotDeposit() {

        Account account =
            new Account("ACC-1001", 1000, "Unverified");

        boolean result = account.deposit(200);

        assertFalse(result);
        assertEquals(1000, account.getBalance(), 0.001);
    }

    @Test
    void unverifiedAccountCannotWithdraw() {

        Account account =
            new Account("ACC-1001", 1000, "Unverified");

        boolean result = account.withdraw(200);

        assertFalse(result);
        assertEquals(1000, account.getBalance(), 0.001);
    }


    // SUSPENDED ACCOUNT

    @Test
    void suspendedAccountCannotDeposit() {

        Account account =
            new Account("ACC-1001", 1000, "Suspended");

        boolean result = account.deposit(200);

        assertFalse(result);
        assertEquals(1000, account.getBalance(), 0.001);
    }

    @Test
    void suspendedAccountCannotWithdraw() {

        Account account =
            new Account("ACC-1001", 1000, "Suspended");

        boolean result = account.withdraw(200);

        assertFalse(result);
        assertEquals(1000, account.getBalance(), 0.001);
    }

    @Test
    void suspendedAccountCannotTransfer() {

        Account source =
            new Account("ACC-1001", 1000, "Suspended");

        Account target =
            new Account("ACC-1002", 500, "Verified");

        boolean result = source.transfer(target, 200, 1000);

        assertFalse(result);
        assertEquals(1000, source.getBalance(), 0.001);
        assertEquals(500, target.getBalance(), 0.001);
    }


    // CLOSED ACCOUNT

    @Test
    void closedAccountCannotDeposit() {

        Account account =
            new Account("ACC-1001", 1000, "Closed");

        boolean result = account.deposit(200);

        assertFalse(result);
        assertEquals(1000, account.getBalance(), 0.001);
    }

    @Test
    void closedAccountCannotWithdraw() {

        Account account =
            new Account("ACC-1001", 1000, "Closed");

        boolean result = account.withdraw(200);

        assertFalse(result);
        assertEquals(1000, account.getBalance(), 0.001);
    }

    @Test
    void closedAccountCannotTransfer() {

        Account source =
            new Account("ACC-1001", 1000, "Closed");

        Account target =
            new Account("ACC-1002", 500, "Verified");

        boolean result = source.transfer(target, 200, 1000);

        assertFalse(result);
        assertEquals(1000, source.getBalance(), 0.001);
        assertEquals(500, target.getBalance(), 0.001);
    }
}
