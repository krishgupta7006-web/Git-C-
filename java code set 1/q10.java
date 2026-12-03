void main() {
    int a = Integer.parseInt(IO.readln());
    int b = Integer.parseInt(IO.readln());

    while (b != 0) {
        int temp = b;
        b = a % b;
        a = temp;
    }

    IO.println(a);
}