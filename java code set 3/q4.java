

class A
{
    void show(Object x)
    {
        IO.println("A-Object");
    }
}

class B extends A
{
    @Override
    void show(Object x)
    {
        IO.println("B-Object");
    }

    void show(String x)
    {
        IO.println("B-String");
    }
}

void main()
{
    A a = new B();

    String s = "Hello";
    Object obj = "Java";

    a.show(s);

    a.show(obj);

    a.show(null);
}
