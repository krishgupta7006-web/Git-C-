
class MyThread extends Thread
{
    MyThread(String name)
    {
        setName(name);
    }

    public void run()
    {
        IO.println(getName() + " Started");

        for(int i = 1; i <= 5; i++)
        {
            IO.println(getName() + ": " + i);
        }

        IO.println(getName() + " Completed");
    }
}

void main()
{
    MyThread t1 = new MyThread("Thread1");
    MyThread t2 = new MyThread("Thread2");
    MyThread t3 = new MyThread("Thread3");

    try
    {
        t1.start();
        t1.join();

        t2.start();
        t2.join();

        t3.start();
        t3.join();
    }
    catch(InterruptedException e)
    {
        IO.println("Main thread interrupted.");
        Thread.currentThread().interrupt();
    }

    IO.println("All threads have completed execution.");
}