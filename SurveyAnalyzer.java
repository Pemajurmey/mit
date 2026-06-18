//pemajurmey

class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew: $" + amount);
        } else {
            System.out.println("Invalid withdrawal: insufficient funds or negative amount.");
        }
    }
}

public class ATMSimulation {
    public static void main(String[] args) {
        BankAccount account = new BankAccount(1000.0);

        account.deposit(500);
        account.withdraw(200);
        account.withdraw(5000); // should fail - insufficient funds
        account.withdraw(-50);  // should fail - negative amount

        System.out.println("Final balance: $" + account.getBalance());
    }
}
