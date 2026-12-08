class Maximum
{
    static <T extends Comparable<T>>

       T findMax(T a, T b, T c)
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
    Integer a = 10;
    Integer b = 20;
    Integer c = 15;

    IO.println("Maximum Integer: " + Maximum.findMax(a, b, c));
    Double x = 10.5;
    Double y = 20.5;
    Double z = 15.5;

    IO.println("Maximum Double: " + Maximum.findMax(x, y, z));
    String s1 = "Web Technology";
    String s2 = "C++ programming";
    String s3 = "C programming";

    IO.println("Maximum String: " + Maximum.findMax(s1, s2, s3));
}