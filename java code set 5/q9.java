


class Buffer
{
    int data;
    boolean available = false;

    synchronized void produce(int value)
    {
        try
        {
            while(available)
            {
                wait();
            }

            data = value;

            IO.println("Produced: " + data);

            available = true;

            notify();
        }
        catch(InterruptedException e)
        {
            IO.println("Producer interrupted.");
            Thread.currentThread().interrupt();
        }
    }

    synchronized void consume()
    {
        try
        {
            while(!available)
            {
                wait();
            }

            IO.println("Consumed: " + data);

            available = false;

            notify();
        }
        catch(InterruptedException e)
        {
            IO.println("Consumer interrupted.");
            Thread.currentThread().interrupt();
        }
    }
}

class Producer extends Thread
{
    Buffer buffer;

    Producer(Buffer b)
    {
        buffer = b;
    }

    public void run()
    {
        for(int i = 1; i <= 5; i++)
        {
            buffer.produce(i);
        }
    }
}

class Consumer extends Thread
{
    Buffer buffer;

    Consumer(Buffer b)
    {
        buffer = b;
    }

    public void run()
    {
        for(int i = 1; i <= 5; i++)
        {
            buffer.consume();
        }
    }
}

void main()
{
    Buffer b = new Buffer();

    Producer p = new Producer(b);
    Consumer c = new Consumer(b);

    p.start();
    c.start();

    try
    {
        p.join();
        c.join();
    }
    catch(InterruptedException e)
    {
        IO.println("Main thread interrupted.");
        Thread.currentThread().interrupt();
    }

    IO.println("Producer and Consumer completed.");
}