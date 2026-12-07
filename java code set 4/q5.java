
class Box<T>
{
    T value;

    
    Box(T value)
    {
        this.value = value;
    }

    
    void setValue(T value)
    {
        this.value = value;
    }

    
    T getValue()
    {
        return value;
    }
}


void main()
{

    Box<Integer> b1 = new Box<>(100);

   
    Box<String> b2 = new Box<>("Hello Java");


    Box<Double> b3 = new Box<>(25.75);

    IO.println("===== INTEGER BOX =====");
    IO.println("Value: " + b1.getValue());

    IO.println("\n===== STRING BOX =====");
    IO.println("Value: " + b2.getValue());

    IO.println("\n===== DOUBLE BOX =====");
    IO.println("Value: " + b3.getValue());

    b1.setValue(200);
    b2.setValue("Welcome");
    b3.setValue(50.50);

    IO.println("Integer: " + b1.getValue());
    IO.println("String: " + b2.getValue());
    IO.println("Double: " + b3.getValue());
}
