package project;
import java.util.*;
public class GuessTheNumber {




    public static void main(String[] args) {

        Random random = new Random();
        Scanner sc = new Scanner(System.in);

        int secretNumber = random.nextInt(100) + 1; // 1 to 100
        int guess = 0;
        int attempts = 0;

        System.out.println("===== Guess The Number Game =====");
        System.out.println("I have chosen a number between 1 and 100.");

        while (guess != secretNumber) {

            System.out.print("Enter your guess: ");
            guess = sc.nextInt();
            attempts++;

            if (guess < secretNumber) {
                System.out.println("Too Low!");
            }
            else if (guess > secretNumber) {
                System.out.println("Too High!");
            }
            else {
                System.out.println("Congratulations!");
                System.out.println("You guessed the correct number.");
                System.out.println("Attempts: " + attempts);
            }
        }

        sc.close();
    }
}

    

