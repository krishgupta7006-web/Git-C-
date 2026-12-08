

class BankAccount
{
    int balance = 10000;

    synchronized void withdraw(int amount)
    {
        IO.println(Thread.currentThread().getName() + " is trying to withdraw " + amount);

        if(balance >= amount)
        {
            IO.println("Withdrawal successful.");

            balance = balance - amount;

            IO.println("Remaining Balance: " + balance);
        }
        else
        {
            IO.println("Insufficient Balance.");
        }
    }
}

class WithdrawThread extends Thread
{
    BankAccount account;

    WithdrawThread(BankAccount account, String name)
    {
        this.account = account;
        setName(name);
    }

    public void run()
    {
        account.withdraw(7000);
    }
}

void main()
{
    BankAccount account = new BankAccount();

    WithdrawThread t1 = new WithdrawThread(account, "Thread 1");
    WithdrawThread t2 = new WithdrawThread(account, "Thread 2");

    t1.start();
    t2.start();

    try
    {
        t1.join();
        t2.join();
    }
    catch(InterruptedException e)
    {
        IO.println("Thread interrupted.");
    }

    IO.println("Final Balance: " + account.balance);
}