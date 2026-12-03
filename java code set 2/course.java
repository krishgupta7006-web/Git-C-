
import java.util.ArrayList;
import java.util.HashMap;

class Course {
    String code;
    String name;
    int capacity;

    Course(String code, String name, int capacity) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
    }
}

class Student {
    String id;
    String name;

    Student(String id, String name) {
        this.id = id;
        this.name = name;
    }
}

void main() {
    HashMap<String, Course> courses = new HashMap<>();

    HashMap<String, ArrayList<Student>> registrations =
        new HashMap<>();

    // Add courses
    Course c1 = new Course("C101", "Java", 2);
    Course c2 = new Course("C102", "Python", 3);

    courses.put(c1.code, c1);
    courses.put(c2.code, c2);

    registrations.put(c1.code, new ArrayList<>());
    registrations.put(c2.code, new ArrayList<>());

    // Students
    Student s1 = new Student("S101", "Aamir");
    Student s2 = new Student("S102", "Sara");
    Student s3 = new Student("S103", "Rahul");

    // Register student
    register(courses, registrations, "C101", s1);
    register(courses, registrations, "C101", s2);
    register(courses, registrations, "C101", s3);

    // Display students
    IO.println("Java Course Students:");

    for (Student s : registrations.get("C101")) {
        IO.println(s.id + " " + s.name);
    }
}

void register(
    HashMap<String, Course> courses,
    HashMap<String, ArrayList<Student>> registrations,
    String code,
    Student student
) {
    if (!courses.containsKey(code)) {
        IO.println("Course Not Found");
        return;
    }

    ArrayList<Student> list = registrations.get(code);
    Course course = courses.get(code);

    for (Student s : list) {
        if (s.id.equals(student.id)) {
            IO.println("Already Registered");
            return;
        }
    }

    if (list.size() >= course.capacity) {
        IO.println("Course Full");
        return;
    }

    list.add(student);
    IO.println("Registration Successful: " + student.name);
}