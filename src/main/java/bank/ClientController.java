package bank;

/** TODO: replace with the doctor's ClientController when released. */
public class ClientController {
    private final AccountService service;

    public ClientController(AccountService service) {
        this.service = service;
    }

    public String deposit(Account account, double amount) {
        if (amount <= 0) return "Invalid amount";
        return service.deposit(account, amount) ? "Deposit successful" : "Deposit failed";
    }
}
