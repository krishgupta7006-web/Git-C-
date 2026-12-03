class Student {
    private int roll;
    private String name;
    private int m1, m2, m3;

    Student(int roll, String name, int m1, int m2, int m3) {
        this.roll = roll;
        this.name = name;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
    }

    public int getRoll() {
        return roll;
    }

    public String getName() {
        return name;
    }

    int total() {
        return m1 + m2 + m3;
    }

    double percentage() {
        return total() / 3.0;
    }

    String grade() {
        double p = percentage();

        if (p >= 90) return "A";
        if (p >= 75) return "B";
        if (p >= 60) return "C";
        return "D";
    }

    void display() {
        IO.println("Roll Number: " + getRoll());
        IO.println("Name: " + getName());
        IO.println("Total Marks: " + total() + " / 300");
        IO.println("Percentage: " + percentage() + "%");
        IO.println("Grade: " + grade());
    }
}

void main() {
    Student s = new Student(101, "Aamir", 85, 90, 80);
    s.display();
}