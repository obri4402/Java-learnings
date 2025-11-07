import java.util.Scanner;
import java.util.Random;

public class guessingGame {
    public static void main(String[] args) {


        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int guess;
        int attempts = 0;
        int randomNumber = random.nextInt(1, 11);

        System.out.print("Guess the number\n");

        do{
            System.out.print("Enter a number between 1-10: ");
            guess = scanner.nextInt();
            attempts++;

            if(guess < randomNumber){
                System.out.println("TOO LOW! Try again");
            } else if (guess > randomNumber) {
                System.out.println("TOO HIGH! Try again");

            }
            else {
                System.out.println("Correct! The number was " + randomNumber);
                System.out.println("# of attempts: " + attempts);

            }        }
        while(guess != randomNumber);

        scanner.close();

        }

    }