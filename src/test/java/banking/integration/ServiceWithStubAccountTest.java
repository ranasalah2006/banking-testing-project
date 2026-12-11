package banking.integration;

import banking.Account;
import banking.AccountService;
import banking.ClientController;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServiceWithStubAccountTest {

    private static final double DELTA = 0.001;
    private static final String DEPOSIT_FAILED =
            "Deposit failed: Invalid amount or account closed";
    private static final String WITHDRAW_FAILED =
            "Withdrawal failed: Insufficient funds, suspended/closed account, or invalid amount";

    static class StubAccount extends Account {
        boolean depositResult;
        boolean withdrawResult;
        boolean transferResult;
        double lastDepositAmount = -1;
        double lastWithdrawAmount = -1;

        StubAccount(String number) {
            super(number, 0, "Verified");
        }

        @Override public boolean deposit(double amount) {
            lastDepositAmount = amount;
            return depositResult;
        }

        @Override public boolean withdraw(double amount) {
            lastWithdrawAmount = amount;
            return withdrawResult;
        }

        @Override public boolean transfer(Account target, double amount, double limit) {
            return transferResult;
        }
    }

    private ClientController controller;
    private StubAccount acc1;
    private StubAccount acc2;

    @BeforeEach
    void setUp() {
        AccountService service = new AccountService();
        controller = new ClientController(service);
        acc1 = new StubAccount("ACC-1");
        acc2 = new StubAccount("ACC-2");
        service.addAccount(acc1);
        service.addAccount(acc2);
    }

    @Test // ITM01
    void itm01_depositOk_showsSuccess_andAmountReachesAccount() {
        acc1.depositResult = true;
        assertEquals("Deposit successful", controller.handleDeposit("ACC-1", 250));
        assertEquals(250.0, acc1.lastDepositAmount, DELTA);
    }

    @Test // ITM02
    void itm02_depositRefusedByAccount_showsFailure() {
        acc1.depositResult = false;
        assertEquals(DEPOSIT_FAILED, controller.handleDeposit("ACC-1", 250));
    }

    @Test // ITM03
    void itm03_unknownAccount_showsFailure_noAccountIsCalled() {
        assertEquals(DEPOSIT_FAILED, controller.handleDeposit("ACC-999", 100));
        assertEquals(-1.0, acc1.lastDepositAmount, DELTA);
        assertEquals(-1.0, acc2.lastDepositAmount, DELTA);
    }

    @Test // ITM04
    void itm04_serviceRoutesDepositToTheRightAccount() {
        acc2.depositResult = true;
        controller.handleDeposit("ACC-2", 40);
        assertEquals(40.0, acc2.lastDepositAmount, DELTA);
        assertEquals(-1.0, acc1.lastDepositAmount, DELTA);
    }

    @Test // ITM05
    void itm05_withdrawOk_showsSuccess_andAmountReachesAccount() {
        acc1.withdrawResult = true;
        assertEquals("Withdrawal successful", controller.handleWithdrawal("ACC-1", 100));
        assertEquals(100.0, acc1.lastWithdrawAmount, DELTA);
    }

    @Test // ITM06
    void itm06_withdrawRefusedByAccount_showsFailure() {
        acc1.withdrawResult = false;
        assertEquals(WITHDRAW_FAILED, controller.handleWithdrawal("ACC-1", 100));
    }

    @Test // ITM07
    void itm07_transferOk_showsSuccess() {
        acc1.transferResult = true;
        assertEquals("Transfer successful", controller.handleTransfer("ACC-1", "ACC-2", 100));
    }

    @Test // ITM08
    void itm08_transferRefusedByAccount_showsFailure() {
        acc1.transferResult = false;
        String result = controller.handleTransfer("ACC-1", "ACC-2", 100);
        assertTrue(result.startsWith("Transfer failed: Check status, balance, or transfer limit"));
    }

    @Test // ITM09
    void itm09_unknownTarget_showsAccountNotFound() {
        assertEquals("Transfer failed: Account not found",
                controller.handleTransfer("ACC-1", "ACC-999", 100));
    }
}