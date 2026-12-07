
abstract class Employee
{
    String name;
    int employeeId;

    Employee(String name, int employeeId)
    {
        this.name = name;
        this.employeeId = employeeId;
    }

    abstract double calculateSalary();

    void displayDetails()
    {
        IO.println("Employee Name: " + name);
        IO.println("Employee ID: " + employeeId);
    }
}

class PermanentEmployee extends Employee
{
    double basicSalary;
    double hra;
    double da;

    PermanentEmployee(String name, int employeeId,
                      double basicSalary, double hra, double da)
    {
        super(name, employeeId);

        this.basicSalary = basicSalary;
        this.hra = hra;
        this.da = da;
    }

    @Override
    double calculateSalary()
    {
        return basicSalary + hra + da;
    }
}

class ContractEmployee extends Employee
{
    double hoursWorked;
    double hourlyRate;

    ContractEmployee(String name, int employeeId,
                     double hoursWorked, double hourlyRate)
    {
        super(name, employeeId);

        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    double calculateSalary()
    {
        return hoursWorked * hourlyRate;
    }
}

void main()
{
    PermanentEmployee p =
        new PermanentEmployee("Rahul", 101, 30000, 5000, 3000);

    ContractEmployee c =
        new ContractEmployee("Aman", 102, 100, 200);

    IO.println("===== PERMANENT EMPLOYEE =====");

    p.displayDetails();

    IO.println("Basic Salary: " + p.basicSalary);
    IO.println("HRA: " + p.hra);
    IO.println("DA: " + p.da);

    IO.println("Total Salary: " + p.calculateSalary());

 

    c.displayDetails();

    IO.println("Hours Worked: " + c.hoursWorked);
    IO.println("Hourly Rate: " + c.hourlyRate);

    IO.println("Total Salary: " + c.calculateSalary());
}
