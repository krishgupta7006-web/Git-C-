

class Pair<K, V>
{
    K key;
    V value;

    Pair(K k, V v)
    {
        key = k;
        value = v;
    }

    K getKey()
    {
        return key;
    }

    V getValue()
    {
        return value;
    }
}

void main()
{
    Pair<Integer, String> student = new Pair<>(101, "Krish");

    IO.println("Student Information:");
    IO.println("Roll Number: " + student.getKey());
    IO.println("Name: " + student.getValue());

    IO.println();

    Pair<Integer, Double> employee = new Pair<>(501, 45000.50);

    IO.println("Employee Information:");
    IO.println("Employee ID: " + employee.getKey());
    IO.println("Salary: " + employee.getValue());
}