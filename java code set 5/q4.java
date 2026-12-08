import java.util.ArrayList;

class Stack<T>
{
    ArrayList<T> list = new ArrayList<>();

    void push(T value)
    {
        list.add(value);
    }

    T pop()
    {
        if(isEmpty())
        {
            IO.println("Stack is empty. Cannot pop.");
            return null;
        }

        return list.remove(list.size() - 1);
    }

    T peek()
    {
        if(isEmpty())
        {
            IO.println("Stack is empty.");
            return null;
        }

        return list.get(list.size() - 1);
    }

    boolean isEmpty()
    {
        return list.isEmpty();
    }
}

void main()
{
    Stack<Integer> s1 = new Stack<>();

    s1.push(10);
    s1.push(20);
    s1.push(30);

    IO.println("Integer Stack:");
    IO.println("Top Element: " + s1.peek());
    IO.println("Removed Element: " + s1.pop());
    IO.println("Top Element: " + s1.peek());

    IO.println();

    Stack<String> s2 = new Stack<>();

    s2.push("Apple");
    s2.push("Banana");
    s2.push("Mango");

    IO.println("String Stack:");
    IO.println("Top Element: " + s2.peek());
    IO.println("Removed Element: " + s2.pop());
    IO.println("Top Element: " + s2.peek());

    IO.println();

    Stack<Integer> s3 = new Stack<>();

    IO.println("Empty Stack:");
    s3.pop();
}