

import java.util.ArrayList;

void main()
{
    int num = 100;

    IO.println("Original int value: " + num);

    Integer obj = num;

    IO.println("After Autoboxing: " + obj);


    int n = obj;

    IO.println("After Unboxing: " + n);


    ArrayList<Integer> list = new ArrayList<>();

    list.add(10);
    list.add(20);
    list.add(30);
    list.add(40);
    list.add(50);

    

    int sum = 0;

    for(int x : list)
    {
        IO.println(x);
        sum = sum + x;
    }

   
    double average = (double) sum / list.size();

    IO.println("Sum: " + sum);
    IO.println("Average: " + average);


   
    String str1 = "123";

    int value = Integer.parseInt(str1);

    IO.println("\nString to int: " + value);


    String str2 = "45.75";

    double d = Double.parseDouble(str2);

    IO.println("String to double: " + d);


    int number = 500;

    String str3 = Integer.toString(number);

    IO.println("Integer to String: " + str3);
}
