class Box<T> {
    T value;

    void setValue(T v) {
        value = v;
    }

    T getValue() {
        return value;
    }
}

void main(){  
    Box<Integer> b1 = new Box<>();
    b1.setValue(100);

    Box<String> b2 = new Box<>();
    b2.setValue("Krish");

    Box<Double> b3 = new Box<>();
    b3.setValue(95.5);
    IO.println("Integer Value: " + b1.getValue());
    IO.println("String Value: " + b2.getValue());
    IO.println("Double Value: " + b3.getValue());
}