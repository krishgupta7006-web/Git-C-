import java.util.PriorityQueue;
import java.util.Comparator;

class Patient {
    int id;
    String name;
    int priority;
    int arrival;

    Patient(int id, String name, int priority, int arrival) {
        this.id = id;
        this.name = name;
        this.priority = priority;
        this.arrival = arrival;
    }
}

void main() {
    PriorityQueue<Patient> queue = new PriorityQueue<>(
        Comparator.comparingInt((Patient p) -> p.priority)
                  .thenComparingInt(p -> p.arrival)
    );

    queue.add(new Patient(101, "A", 1, 1));
    queue.add(new Patient(102, "B", 2, 2));
    queue.add(new Patient(103, "C", 1, 3));
    queue.add(new Patient(104, "D", 3, 4));

    IO.println("Patient Processing Order:");

    while (!queue.isEmpty()) {
        Patient p = queue.poll();

        IO.println("Patient " + p.name +
                   " - Priority " + p.priority);
    }
}