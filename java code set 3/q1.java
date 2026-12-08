
class Person
{
    String name;
    int age;

    Person(String name, int age)
    {
        this.name = name;
        this.age = age;

        IO.println("Person Constructor Called");
    }
}

class Employee extends Person
{
    int employeeId;
    double salary;

    Employee(String name, int age, int employeeId, double salary)
    {
        super(name, age);

        this.employeeId = employeeId;
        this.salary = salary;

        IO.println("Employee Constructor Called");
    }
}

class Developer extends Employee
{
    String language;
    String projectName;

    Developer(String name, int age, int employeeId, double salary,
              String language, String projectName)
    {
        super(name, age, employeeId, salary);

        this.language = language;
        this.projectName = projectName;

        IO.println("Developer Constructor Called");
    }

    void display()
    {
        IO.println("\n----- Developer Details -----");

        IO.println("Name: " + name);
        IO.println("Age: " + age);
        IO.println("Employee ID: " + employeeId);
        IO.println("Salary: " + salary);
        IO.println("Programming Language: " + language);
        IO.println("Project Name: " + projectName);
    }
}

void main()
{
    Developer d = new Developer(
        "Krish", 23, 101, 50000,
        "Java", "Student Management System"
    );

    d.display();
}
