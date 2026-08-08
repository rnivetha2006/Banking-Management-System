import java.util.ArrayList;

public class BankService {

    private ArrayList<Account> accounts = new ArrayList<>();

    // Create Account
    public void createAccount(int accountId, String name, double initialBalance) {

        for (Account account : accounts) {
            if (account.getAccountId() == accountId) {
                System.out.println("Account ID already exists!");
                return;
            }
        }

        Account newAccount = new Account(accountId, name, initialBalance);
        accounts.add(newAccount);

        System.out.println("Account created successfully!");
    }

    // Find Account
    private Account findAccount(int accountId) {

        for (Account account : accounts) {
            if (account.getAccountId() == accountId) {
                return account;
            }
        }

        return null;
    }

    // Deposit
    public void deposit(int accountId, double amount) {

        Account account = findAccount(accountId);

        if (account == null) {
            System.out.println("Account not found!");
            return;
        }

        if (amount <= 0) {
            System.out.println("Invalid deposit amount!");
            return;
        }

        account.deposit(amount);

        System.out.println("Deposit successful!");
    }

    // Withdraw
    public void withdraw(int accountId, double amount) {

        Account account = findAccount(accountId);

        if (account == null) {
            System.out.println("Account not found!");
            return;
        }

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
            return;
        }

        if (amount > account.getBalance()) {
            System.out.println("Insufficient balance!");
            return;
        }

        account.withdraw(amount);

        System.out.println("Withdrawal successful!");
    }

    // Balance Check
    public void checkBalance(int accountId) {

        Account account = findAccount(accountId);

        if (account == null) {
            System.out.println("Account not found!");
            return;
        }

        System.out.println("Account Holder: " + account.getAccountHolderName());
        System.out.println("Balance: " + account.getBalance());
    }
}