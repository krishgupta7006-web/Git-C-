

class BankAccount
{
    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance)
    {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void withdraw(double amount)
    {
        if(amount <= 0)
        {
            throw new IllegalArgumentException(
                "Withdrawal amount must be greater than zero."
            );
        }

        if(amount > balance)
        {
            throw new ArithmeticException(
                "Insufficient account balance."
            );
        }

        balance = balance - amount;

        IO.println("Withdrawal Successful!");
        IO.println("Withdrawn Amount: " + amount);
        IO.println("Remaining Balance: " + balance);
    }

    void display()
    {
        IO.println("Account Number: " + accountNumber);
        IO.println("Account Balance: " + balance);
    }
}

void main()
{
    BankAccount account = new BankAccount(101, 10000);

    account.display();

    try
    {
        IO.println("\nProcessing Withdrawal...");

        account.withdraw(3000);
    }
    catch(IllegalArgumentException e)
    {
        IO.println("Error: " + e.getMessage());
    }
    catch(ArithmeticException e)
    {
        IO.println("Error: " + e.getMessage());
    }
    finally
    {
        IO.println("\nTransaction Process Completed.");
    }

    IO.println("\nFinal Account Balance: " + account.balance);
}
