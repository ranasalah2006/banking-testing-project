package bank;

/** TODO: replace with the doctor's AccountService when released. */
public class AccountService {
    public boolean deposit(Account account, double amount) {
        return account.deposit(amount);
    }

    public boolean withdraw(Account account, double amount) {
        return account.withdraw(amount);
    }
}
