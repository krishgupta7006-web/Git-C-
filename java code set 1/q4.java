void main() {
    int n = Integer.parseInt(IO.readln());
    int reverse = 0;

    while (n > 0) {
        int digit = n % 10;
        reverse = reverse * 10 + digit;
        n /= 10;
    }

    IO.println(reverse);
}