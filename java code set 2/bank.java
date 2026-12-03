class BankAccount {
    private int accountNo;
    private String name;
    private double balance;

    BankAccount(int accountNo, String name) {
        this.accountNo = accountNo;
        this.name = name;
        balance = 0;
    }

    BankAccount(int accountNo, String name, double balance) {
        this.accountNo = accountNo;
        this.name = name;
        this.balance = Math.max(0, balance);
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            IO.println("Deposit Successful");
        } else {
            IO.println("Invalid Amount");
        }
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            IO.println("Invalid Amount");
        } else if (amount > balance) {
            IO.println("Insufficient Balance");
        } else {
            balance -= amount;
            IO.println("Withdrawal Successful");
        }
    }

    void displayBalance() {
        IO.println("Account: " + accountNo);
        IO.println("Name: " + name);
        IO.println("Balance: " + balance);
    }
}

void main() {
    BankAccount a1 = new BankAccount(1001, "Aamir");
    BankAccount a2 = new BankAccount(1002, "Sara", 5000);

    a1.deposit(2000);
    a2.withdraw(1500);

    a1.displayBalance();
    a2.displayBalance();
}