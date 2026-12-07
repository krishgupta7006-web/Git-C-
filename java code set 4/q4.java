
interface Printable
{
    void print();
}

interface Scannable
{
    void scan();
}

class MultiFunctionPrinter implements Printable, Scannable
{
    @Override
    public void print()
    {
        IO.println("Printing Document...");
    }

    @Override
    public void scan()
    {
        IO.println("Scanning Document...");
    }
}

class BasicPrinter implements Printable
{
    @Override
    public void print()
    {
        IO.println("Basic Printer Printing Document...");
    }
}


void main()
{

    MultiFunctionPrinter m = new MultiFunctionPrinter();

    m.print();
    m.scan();

    

    BasicPrinter b = new BasicPrinter();

    b.print();


    Printable p = new MultiFunctionPrinter();
    p.print();

    Scannable s = new MultiFunctionPrinter();
    s.scan();
}
