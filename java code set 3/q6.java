
abstract class Employee
{
    int employeeId;
    String name;

    Employee(int employeeId, String name)
    {
        this.employeeId = employeeId;
        this.name = name;
    }

    abstract double calculateSalary();

    void display()
    {
        IO.println("Employee ID: " + employeeId);
        IO.println("Name: " + name);
    }
}

class PermanentEmployee extends Employee
{
    double basicSalary;
    double bonus;

    PermanentEmployee(int employeeId, String name,
                      double basicSalary, double bonus)
    {
        super(employeeId, name);

        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    @Override
    double calculateSalary()
    {
        return basicSalary + bonus;
    }

    // Method overloading
    double calculateSalary(double extraBonus)
    {
        return basicSalary + bonus + extraBonus;
    }
}

class ContractEmployee extends Employee
{
    int workingDays;
    double dailyRate;

    ContractEmployee(int employeeId, String name,
                    int workingDays, double dailyRate)
    {
        super(employeeId, name);

        this.workingDays = workingDays;
        this.dailyRate = dailyRate;
    }

    @Override
    double calculateSalary()
    {
        return workingDays * dailyRate;
    }
}

class CommissionEmployee extends Employee
{
    double basicSalary;
    double sales;
    double commissionRate;

    CommissionEmployee(int employeeId, String name,
                       double basicSalary, double sales,
                       double commissionRate)
    {
        super(employeeId, name);

        this.basicSalary = basicSalary;
        this.sales = sales;
        this.commissionRate = commissionRate;
    }

    @Override
    double calculateSalary()
    {
        return basicSalary + (sales * commissionRate / 100);
    }
}

void main()
{
    PermanentEmployee p =
        new PermanentEmployee(101, "Krish", 40000, 5000);

    ContractEmployee c =
        new ContractEmployee(102, "Rahul", 20, 1000);

    CommissionEmployee m =
        new CommissionEmployee(103, "Amit", 20000, 100000, 5);

    
    IO.println("Permanent Salary with Extra Bonus: " + p.calculateSalary(3000));

    
    Employee employees[] = {p, c, m};

   

    for(int i = 0; i < employees.length; i++)
    {
        employees[i].display();

        IO.println("Salary:" + employees[i].calculateSalary());

       
    }
}
