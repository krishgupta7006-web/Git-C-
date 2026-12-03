class Employee {
    private int id;
    private String name;
    private double basic;

    Employee(int id, String name, double basic) {
        this.id = id;
        this.name = name;
        this.basic = basic;
    }

    double grossSalary() {
        double hra = basic * 0.20;
        double da = basic * 0.10;
        double bonus = basic > 50000 ? basic * 0.05 : 0;

        return basic + hra + da + bonus;
    }

    void display() {
        IO.println("ID: " + id);
        IO.println("Name: " + name);
        IO.println("Basic Salary: " + basic);
        IO.println("Gross Salary: " + grossSalary());
        
    }

    static Employee compare(Employee e1, Employee e2) {
        return e1.grossSalary() > e2.grossSalary() ? e1 : e2;
    }

    String getName() {
        return name;
    }
}

void main() {
    Employee e1 = new Employee(101, "Aamir", 40000);
    Employee e2 = new Employee(102, "Sara", 60000);
    Employee e3 = new Employee(103, "Rahul", 50000);

    e1.display();
    e2.display();
    e3.display();

    Employee higher = Employee.compare(e1, e2);

    IO.println("Higher Salary: " + higher.getName());
}