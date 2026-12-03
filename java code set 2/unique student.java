import java.util.HashSet;
import java.util.Objects;

class Student {
    int regNo;
    String name;

    Student(int regNo, String name) {
        this.regNo = regNo;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (!(obj instanceof Student s)) return false;

        return regNo == s.regNo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(regNo);
    }

    void display() {
        IO.println(regNo + " " + name);
    }
}

void main() {
    HashSet<Student> students = new HashSet<>();

    Student s1 = new Student(101, "Aamir");
    Student s2 = new Student(101, "Aamir Khan");
    Student s3 = new Student(102, "Sara");

    students.add(s1);
    students.add(s2);
    students.add(s3);

    IO.println("Registered Students:");

    for (Student s : students) {
        s.display();
    }

    IO.println("Already Registered: " + students.contains(s2));
}