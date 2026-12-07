
class Account
{
    protected int accountNumber;
    protected double balance;

    Account(int accountNumber, double balance)
    {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount)
    {
        if(amount > 0)
        {
            balance = balance + amount;
            IO.println("Deposited: " + amount);
        }
        else
        {
            IO.println("Invalid deposit amount");
        }
    }

    void deposit(double amount, String description)
    {
        if(amount > 0)
        {
            balance = balance + amount;

            IO.println("Deposited: " + amount);
            IO.println("Description: " + description);
        }
        else
        {
            IO.println("Invalid deposit amount");
        }
    }

    void withdraw(double amount)
    {
        if(amount > 0 && amount <= balance)
        {
            balance = balance - amount;
            IO.println("Withdrawal successful");
        }
        else
        {
            IO.println("Withdrawal rejected");
        }
    }

    double calculateInterest()
    {
        return 0;
    }

    void display()
    {
        IO.println("Account Number: " + accountNumber);
        IO.println("Balance: " + balance);
    }
}

class SavingsAccount extends Account
{
    SavingsAccount(int accountNumber, double balance)
    {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount)
    {
        if(amount > 0 && balance - amount >= 1000)
        {
            balance = balance - amount;
            IO.println("Savings withdrawal successful");
        }
        else
        {
            IO.println("Withdrawal rejected: Minimum balance of 1000 required");
        }
    }

    @Override
    double calculateInterest()
    {
        return balance * 4 / 100;
    }
}

class CurrentAccount extends Account
{
    CurrentAccount(int accountNumber, double balance)
    {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount)
    {
        if(amount > 0 && balance - amount >= -5000)
        {
            balance = balance - amount;
            IO.println("Current account withdrawal successful");
        }
        else
        {
            IO.println("Withdrawal rejected: Overdraft limit exceeded");
        }
    }
}

void main()
{
    SavingsAccount s = new SavingsAccount(101, 10000);

    CurrentAccount c = new CurrentAccount(102, 20000);

    s.deposit(2000);
    s.deposit(1000, "Salary");

    c.deposit(5000, "Business payment");

   
    Account accounts[] = {s, c};

    double withdrawals[] = {2000, 28000};

    for(int i = 0; i < accounts.length; i++)
    {
        IO.println("\n Processing Account");

        accounts[i].withdraw(withdrawals[i]);

        accounts[i].display();

        IO.println("Interest: " + accounts[i].calculateInterest());
    }
}
