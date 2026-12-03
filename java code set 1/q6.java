void main() {
    int n = Integer.parseInt(IO.readln());
    boolean prime = true;

    if (n <= 1) {
        prime = false;
    } else {
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                prime = false;
                break;
            }
        }
    }

    if (prime) {
        IO.println("Prime Number");
    } else {
        IO.println("Not Prime Number");
    }
}