
class Calculator
{
    void calculate(int a, int b)
    {
        IO.println("int, int method: " + (a + b));
    }

    void calculate(double a, double b)
    {
        IO.println("double, double method: " + (a + b));
    }

    void calculate(long a, long b)
    {
        IO.println("long, long method: " + (a + b));
    }

    void calculate(int a, double b)
    {
        IO.println("int, double method: " + (a + b));
    }
}

void main()
{
    Calculator c = new Calculator();

    c.calculate(10, 20);
    c.calculate(10L, 20L);
    c.calculate(10.5, 20.5);
    c.calculate(10, 20.5);

    c.calculate(10L, 20L);

    c.calculate(10, 20.5f);
    c.calculate(10L, 20.5f);
    c.calculate(10.5f, 20.5f);
}
