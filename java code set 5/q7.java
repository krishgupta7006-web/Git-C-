

class EvenNumbers implements Runnable
{
    public void run()
    {
        IO.println("Even Thread: " + Thread.currentThread().getName());

        for(int i = 2; i <= 20; i += 2)
        {
            IO.println(i);
        }
    }
}

class OddNumbers implements Runnable
{
    public void run()
    {
        IO.println("Odd Thread: " + Thread.currentThread().getName());

        for(int i = 1; i <= 20; i += 2)
        {
            IO.println(i);
        }
    }
}

void main()
{
    EvenNumbers even = new EvenNumbers();
    OddNumbers odd = new OddNumbers();

    Thread t1 = new Thread(even, "Even Thread");
    Thread t2 = new Thread(odd, "Odd Thread");

    t1.start();
    t2.start();
}