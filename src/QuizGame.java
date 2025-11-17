import java.util.Scanner;

public class QuizGame {
    public static void main(String[] args) {

        //JAVA QUIZ GAME

        //QUESTIONS ARRAY[]
        String[] questions = {"What's my name? ",
                "What is my favorite color? ",
                "What I wanted to be? ",
                "Where do I live? "};
        //OPTIONS ARRAY[]
        String[][] options = {{"1. Joji", "2. Aubrey", "3. Nastor"},
                {"1. Blue", "2. Red", "3. Black", "4. Orange"},
                {"1. Pilot", "2. Chef", "3. Software Engineer", "4. Beggar"},
                {"1. Pangasinan", "2. Cavite", "3. Manila"}};
        //DECLARE VARIABLE
        int[] answers = {2, 4, 3, 2};
        int score = 0;
        int guess = 0;

        Scanner scanner = new Scanner(System.in);

        //WELCOME MESSAGE
        System.out.println("------------------------");
        System.out.println("WELCOME TO MY QUIZ GAME!");
        System.out.println("------------------------");

        //QUESTION (LOOP)

        for (int i = 0; i < questions.length; i++) {
            System.out.println("\n" + questions[i]);

            //OPTION
            for (String option : options[i]) {
                System.out.println(option);

            }
            // GET GUESS FROM USER
            System.out.print("Enter your answer: ");
            guess = scanner.nextInt();

            //CHECK GUESS
            if (guess == answers[i]) {
                System.out.println("\nCORRECT!");
                score++;

            } else {
                System.out.println("\nWRONG!");
            }
        }

        //DISPLAY FINAL SCORE
        System.out.println("Your final score is " + score + " out of " + questions.length);



        scanner.close();
    }
}
