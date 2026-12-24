import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int secretNumber = 50;
        int attempts = 0;
        int guess;

        do {
            System.out.print("Guess the number: ");
            guess = sc.nextInt();

            attempts++;

            if (guess < secretNumber) {
                System.out.println("Too low!");
            } else if (guess > secretNumber) {
                System.out.println("Too high!");
            } else {
                System.out.println("Correct guess!");
            }

        } while (guess != secretNumber);

        System.out.println("Total attempts: " + attempts);

        sc.close();
    }
}