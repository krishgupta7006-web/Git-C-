
class Maximum
{

    static <T extends Comparable<T>> T findMaximum(T a, T b, T c)
    {
        T max = a;

        if(b.compareTo(max) > 0)
        {
            max = b;
        }

        if(c.compareTo(max) > 0)
        {
            max = c;
        }

        return max;
    }
}


void main()
{
   

    int a = Maximum.findMaximum(10, 50, 30);

    IO.println("Maximum Integer: " + a);

    
    double b = Maximum.findMaximum(12.5, 45.8, 30.2);

    IO.println("Maximum Double: " + b);

    

    String c = Maximum.findMaximum("Apple", "Mango", "Banana");

    IO.println("Maximum String: " + c);
}
