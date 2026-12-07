
import java.util.InputMismatchException;

void main()
{
    try
    {
       
        IO.println("Enter First Number:");
        int a = Integer.parseInt(IO.readln());

        IO.println("Enter Second Number:");
        int b = Integer.parseInt(IO.readln());

      
        int result = a / b;

        IO.println("Division Result: " + result);
    }

    catch(ArithmeticException e)
    {
        IO.println("Error: Cannot divide by zero.");
    }

    catch(NumberFormatException e)
    {
        IO.println("Error: Please enter numeric values only.");
    }

    finally
    {
        IO.println("Program Execution Completed");
    }
}
