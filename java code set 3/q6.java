
abstract class Employee
{
    int id;
    String name;

    Employee(int id, String name)
    {
        this.id = id;
        this.name = name;
    }

    abstract double calculateSalary();

    void display()
    {
        IO.println("Employee ID: " + id);
        IO.println("Employee Name: " + name);
    }
}


class PermanentEmployee extends Employee
{
    double basicSalary;
    double allowance;

    PermanentEmployee(int id, String name, double basicSalary, double allowance)
    {
        super(id, name);
        this.basicSalary = basicSalary;
        this.allowance = allowance;
    }

    @Override
    double calculateSalary()
    {
        return basicSalary + allowance;
    }

    double calculateSalary(double bonus)
    {
        return basicSalary + allowance + bonus;
    }
}

class ContractEmployee extends Employee
{
    double hours;
    double ratePerHour;

    ContractEmployee(int id, String name, double hours, double ratePerHour)
    {
        super(id, name);
        this.hours = hours;
        this.ratePerHour = ratePerHour;
    }

    @Override
    double calculateSalary()
    {
        return hours * ratePerHour;
    }
}


class CommissionEmployee extends Employee
{
    double sales;
    double commissionRate;

    CommissionEmployee(int id, String name, double sales, double commissionRate)
    {
        super(id, name);
        this.sales = sales;
        this.commissionRate = commissionRate;
    }

    @Override
    double calculateSalary()
    {
        return sales * commissionRate / 100;
    }
}


void main()
{
    Employee[] employees =
    {
        new PermanentEmployee(101, "Rahul", 30000, 5000),
        new ContractEmployee(102, "Aman", 100, 200),
        new CommissionEmployee(103, "Rohit", 100000, 10)
    };

 

    for(Employee e : employees)
    {
        e.display();

        IO.println("Salary: " + e.calculateSalary());

    }

    PermanentEmployee p =
        new PermanentEmployee(104, "Krish", 30000, 5000);

    IO.println("Salary with Bonus: " + p.calculateSalary(5000));
}
