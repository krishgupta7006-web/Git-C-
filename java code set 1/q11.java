import java.util.Random;

void main() {
    Random rand = new Random();

    int secret = rand.nextInt(100) + 1;
    int guess;
    int attempts = 0;

    IO.println("Guess a number between 1 and 100");

    do {
        guess = Integer.parseInt(IO.readln());
        attempts++;

        if (guess < secret) {
            IO.println("Too Low!");
        } else if (guess > secret) {
            IO.println("Too High!");
        } else {
            IO.println("Correct! Attempts: " + attempts);
        }

    } while (guess != secret);
}