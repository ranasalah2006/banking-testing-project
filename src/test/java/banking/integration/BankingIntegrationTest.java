package banking.integration;

import banking.Account;
import banking.AccountService;
import banking.ClientController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BankingIntegrationTest {

    private static final double DELTA = 0.001;
    private static final String DEPOSIT_FAILED =
            "Deposit failed: Invalid amount or account closed";
    private static final String WITHDRAW_FAILED =
            "Withdrawal failed: Insufficient funds, suspended/closed account, or invalid amount";
    private static final String TRANSFER_FAILED_PREFIX =
            "Transfer failed: Check status, balance, or transfer limit";

    private AccountService service;
    private ClientController controller;
    private Account alice;      // ACC-1, 1000, Verified
    private Account bob;        // ACC-2, 500, Verified
    private Account closed;     // ACC-3, 300, Closed
    private Account suspended;  // ACC-4, 400, Suspended
    private Account rich;       // ACC-5, 5000, Verified

    @BeforeEach
    void setUp() {
        service = new AccountService();
        controller = new ClientController(service);
        alice = new Account("ACC-1", 1000.0, "Verified");
        bob = new Account("ACC-2", 500.0, "Verified");
        closed = new Account("ACC-3", 300.0, "Closed");
        suspended = new Account("ACC-4", 400.0, "Suspended");
        rich = new Account("ACC-5", 5000.0, "Verified");
        service.addAccount(alice);
        service.addAccount(bob);
        service.addAccount(closed);
        service.addAccount(suspended);
        service.addAccount(rich);
    }

    @Test // IT01
    void it01_validDeposit_showsSuccess_andIncreasesBalance() {
        assertEquals("Deposit successful", controller.handleDeposit("ACC-1", 250));
        assertEquals(1250.0, alice.getBalance(), DELTA);
    }

    @Test // IT02
    void it02_depositToClosedAccount_fails_balanceUnchanged() {
        assertEquals(DEPOSIT_FAILED, controller.handleDeposit("ACC-3", 100));
        assertEquals(300.0, closed.getBalance(), DELTA);
    }

    @Test // IT03
    void it03_negativeDeposit_fails_balanceUnchanged() {
        assertEquals(DEPOSIT_FAILED, controller.handleDeposit("ACC-1", -50));
        assertEquals(1000.0, alice.getBalance(), DELTA);
    }

    @Test // IT04
    void it04_depositToUnknownAccount_fails() {
        assertEquals(DEPOSIT_FAILED, controller.handleDeposit("ACC-999", 100));
    }

    @Test // IT05
    void it05_validWithdrawal_showsSuccess_andDecreasesBalance() {
        assertEquals("Withdrawal successful", controller.handleWithdrawal("ACC-1", 400));
        assertEquals(600.0, alice.getBalance(), DELTA);
    }

    @Test // IT06
    void it06_withdrawalMoreThanBalance_fails_balanceUnchanged() {
        assertEquals(WITHDRAW_FAILED, controller.handleWithdrawal("ACC-1", 1000.01));
        assertEquals(1000.0, alice.getBalance(), DELTA);
    }

    @Test // IT07
    void it07_withdrawalFromSuspendedAccount_fails_balanceUnchanged() {
        assertEquals(WITHDRAW_FAILED, controller.handleWithdrawal("ACC-4", 100));
        assertEquals(400.0, suspended.getBalance(), DELTA);
    }

    @Test // IT08
    void it08_validTransfer_movesMoneyBetweenAccounts() {
        assertEquals("Transfer successful", controller.handleTransfer("ACC-1", "ACC-2", 300));
        assertEquals(700.0, alice.getBalance(), DELTA);
        assertEquals(800.0, bob.getBalance(), DELTA);
    }

    @Test // IT09
    void it09_transferExactlyAtLimit_succeeds() {
        assertEquals("Transfer successful", controller.handleTransfer("ACC-1", "ACC-2", 1000));
        assertEquals(0.0, alice.getBalance(), DELTA);
        assertEquals(1500.0, bob.getBalance(), DELTA);
    }

    @Test // IT10
    void it10_transferAboveLimit_fails_balancesUnchanged() {
        String result = controller.handleTransfer("ACC-5", "ACC-2", 1000.01);
        assertTrue(result.startsWith(TRANSFER_FAILED_PREFIX));
        assertEquals(5000.0, rich.getBalance(), DELTA);
        assertEquals(500.0, bob.getBalance(), DELTA);
    }

    @Test // IT11
    void it11_transferToUnknownAccount_showsNotFound() {
        assertEquals("Transfer failed: Account not found",
                controller.handleTransfer("ACC-1", "ACC-999", 100));
        assertEquals(1000.0, alice.getBalance(), DELTA);
    }

    @Test // IT12
    void it12_transferToClosedAccount_fails_balancesUnchanged() {
        String result = controller.handleTransfer("ACC-1", "ACC-3", 100);
        assertTrue(result.startsWith(TRANSFER_FAILED_PREFIX));
        assertEquals(1000.0, alice.getBalance(), DELTA);
        assertEquals(300.0, closed.getBalance(), DELTA);
    }

    @Test // IT13
    void it13_depositThenWithdrawThenTransfer_endToEnd() {
        assertEquals("Deposit successful", controller.handleDeposit("ACC-1", 200));
        assertEquals("Withdrawal successful", controller.handleWithdrawal("ACC-1", 150));
        assertEquals("Transfer successful", controller.handleTransfer("ACC-1", "ACC-2", 50));
        assertEquals(1000.0, alice.getBalance(), DELTA);
        assertEquals(550.0, bob.getBalance(), DELTA);
    }
}