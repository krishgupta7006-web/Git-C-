import java.util.ArrayList;
import java.util.Comparator;

class Employee {
    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    void display() {
        IO.println(id + " " + name + " " +
                   department + " " + salary);
    }
}

void main() {
    ArrayList<Employee> employees = new ArrayList<>();

    employees.add(new Employee(101, "Aamir", "IT", 50000));
    employees.add(new Employee(102, "Sara", "HR", 60000));
    employees.add(new Employee(103, "Rahul", "IT", 45000));
    employees.add(new Employee(104, "Aman", "Sales", 70000));
    employees.add(new Employee(105, "Riya", "HR", 55000));

   
    employees.sort(
        Comparator.comparingDouble(e -> e.salary)
    );

    IO.println("Salary Ascending:");

    for (Employee e : employees) {
        e.display();
    }

    
    employees.sort(
        Comparator.comparing(e -> e.name)
    );

    IO.println("\nAlphabetical Order:");

    for (Employee e : employees) {
        e.display();
    }

    IO.println("\nIT Department:");

    for (Employee e : employees) {
        if (e.department.equals("IT")) {
            e.display();
        }
    }

    employees.sort(
        Comparator.comparingDouble(
            (Employee e) -> e.salary
        ).reversed()
    );

    IO.println("\nTop 3 Highest Paid:");

    for (int i = 0; i < Math.min(3, employees.size()); i++) {
        employees.get(i).display();
    }
}