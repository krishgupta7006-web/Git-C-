void main() {
    int n = Integer.parseInt(IO.readln());
    long fact = 1;

    for (int i = 1; i <= n; i++) {
        fact *= i;
    }

    IO.println(fact);
}