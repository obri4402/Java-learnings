import java.util.Random;
import java.util.Scanner;

public class rockpaperscissorGAME {

    public static void main(String[] args){

        //ROCK PAPER SCISSORS GAME

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        String[] choices = {"rock", "paper", "scissors"}; // Changed to lowercase
        String playerChoice;
        String comChoice;
        String playAgain = "yes";

        do {
            // GET CHOICE FROM THE USER
            System.out.print("Enter your move (rock, paper, scissors): ");
            playerChoice = scanner.nextLine().toLowerCase();

            if (!playerChoice.equals("rock") &&
                    !playerChoice.equals("paper") &&
                    !playerChoice.equals("scissors")) {
                System.out.println("Invalid Choice");
                continue;
            }
            // GET RANDOM CHOICE FOR THE COMPUTER
            comChoice = choices[random.nextInt(3)];
            System.out.println("Computer choice: " + comChoice);

            // CHECK WIN CONDITION

            if (playerChoice.equals(comChoice)) {
                System.out.println("It's a tie!");
            } else if ((playerChoice.equals("rock") && comChoice.equals("scissors")) ||
                    (playerChoice.equals("paper") && comChoice.equals("rock")) ||
                    playerChoice.equals("scissors") && comChoice.equals("paper")) {
                System.out.println("You win!");
            } else {
                System.out.println("\nYou lose!");
            }
            // ASK TO PLAY AGAIN

            System.out.print("Play again? (yes/no): ");
            playAgain = scanner.nextLine().toLowerCase();
        }
        while (playAgain.equals("yes"));

        // GOODBYE MESSAGE
        System.out.println("\nThanks for playing <3");
        scanner.close();
    }
}