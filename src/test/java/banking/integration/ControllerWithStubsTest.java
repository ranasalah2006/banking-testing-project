package banking.integration;

import banking.Account;
import banking.AccountService;
import banking.ClientController;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ControllerWithStubsTest {

    static class StubAccountService extends AccountService {
        boolean depositResult;
        boolean withdrawResult;
        Account accountToReturn;

        @Override public boolean processDeposit(String n, double a) { return depositResult; }
        @Override public boolean processWithdrawal(String n, double a) { return withdrawResult; }
        @Override public Account findAccount(String n) { return accountToReturn; }
    }

    static class StubAccount extends Account {
        private final boolean transferResult;

        StubAccount(boolean transferResult) {
            super("STUB", 0, "Verified");
            this.transferResult = transferResult;
        }

        @Override public boolean transfer(Account t, double a, double l) { return transferResult; }
    }

    @Test // ITS01
    void its01_stubSaysDepositOk_controllerShowsSuccess() {
        StubAccountService stub = new StubAccountService();
        stub.depositResult = true;
        assertEquals("Deposit successful", new ClientController(stub).handleDeposit("ANY", 100));
    }

    @Test // ITS02
    void its02_stubSaysDepositFails_controllerShowsFailure() {
        StubAccountService stub = new StubAccountService();
        stub.depositResult = false;
        assertEquals("Deposit failed: Invalid amount or account closed",
                new ClientController(stub).handleDeposit("ANY", 100));
    }

    @Test // ITS03
    void its03_stubSaysWithdrawOk_controllerShowsSuccess() {
        StubAccountService stub = new StubAccountService();
        stub.withdrawResult = true;
        assertEquals("Withdrawal successful", new ClientController(stub).handleWithdrawal("ANY", 100));
    }

    @Test // ITS04
    void its04_stubSaysWithdrawFails_controllerShowsFailure() {
        StubAccountService stub = new StubAccountService();
        stub.withdrawResult = false;
        assertEquals("Withdrawal failed: Insufficient funds, suspended/closed account, or invalid amount",
                new ClientController(stub).handleWithdrawal("ANY", 100));
    }

    @Test // ITS05
    void its05_stubFindsNoAccount_transferShowsNotFound() {
        StubAccountService stub = new StubAccountService();
        stub.accountToReturn = null;
        assertEquals("Transfer failed: Account not found",
                new ClientController(stub).handleTransfer("A", "B", 100));
    }

    @Test // ITS06
    void its06_stubAccountTransferOk_controllerShowsSuccess() {
        StubAccountService stub = new StubAccountService();
        stub.accountToReturn = new StubAccount(true);
        assertEquals("Transfer successful",
                new ClientController(stub).handleTransfer("A", "B", 100));
    }

    @Test // ITS07
    void its07_stubAccountTransferFails_controllerShowsFailure() {
        StubAccountService stub = new StubAccountService();
        stub.accountToReturn = new StubAccount(false);
        String result = new ClientController(stub).handleTransfer("A", "B", 100);
        assertTrue(result.startsWith("Transfer failed: Check status, balance, or transfer limit"));
    }
}