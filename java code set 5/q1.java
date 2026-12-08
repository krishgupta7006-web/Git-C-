class Calculator<T extends Number> {
    T num1;
    T num2;

    Calculator(T a, T b) {
        num1 = a;
        num2 = b;
    }

    void calculate() {
     double a = num1.doubleValue();
        double b = num2.doubleValue();

        IO.println("Addition: " + (a + b));
        IO.println("Subtraction: " + (a - b));
        IO.println("Multiplication: " + (a * b));

        if (b == 0) {
            IO.println("Division: Cannot divide by zero");
        } else {
            IO.println("Division: " + (a / b));
        }
    }
}

void main() {
    Calculator<Integer> c1 = new Calculator<>(20, 10);

    IO.println("Integer Calculator:");
    c1.calculate();

    IO.println();

    Calculator<Double> c2 = new Calculator<>(20.5, 5.0);

    IO.println("Double Calculator:");
    c2.calculate();
}