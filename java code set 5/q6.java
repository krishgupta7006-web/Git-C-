

class FirstThread extends Thread
{
    FirstThread()
    {
        setName("First Thread");
    }

    public void run()
    {
        IO.println("Thread Name: " + getName());

        for(int i = 1; i <= 10; i++)
        {
            IO.println(i);
        }
    }
}

class SecondThread extends Thread
{
    SecondThread()
    {
        setName("Second Thread");
    }

    public void run()
    {
        IO.println("Thread Name: " + getName());

        for(int i = 10; i >= 1; i--)
        {
            IO.println(i);
        }
    }
}

void main()
{
    FirstThread t1 = new FirstThread();
    SecondThread t2 = new SecondThread();

    t1.start();
    t2.start();
}