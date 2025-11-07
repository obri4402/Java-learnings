import java.util.Scanner;

public class activity20 {
    public static void main(String[] args){

        //while loop = repeat some code forever
        // while some condition remains true

        /*
        Scanner scanner = new Scanner(System.in);

        String name = "";

        while(name.isEmpty()){
            System.out.print("Enter your name: ");
            name = scanner.nextLine();
        }
        System.out.println("Hello " + name);

        scanner.close();

         */
        Scanner scanner = new Scanner(System.in);

        /*
        String response = "";

        while(!response.equals("Q")){
            System.out.println("You are playing a game");
            System.out.print("Press Q to quit: ");
            response = scanner.next().toUpperCase();

        }
        System.out.println("\nYou've quit the game");

         */
        int age = 0;

        System.out.println("Enter age: ");
        age = scanner.nextInt();

        do {
            System.out.println("Your age can't be negative");
            System.out.print("Enter your age: ");
            age = scanner.nextInt();
        }
        while (age < 0);
        System.out.println("You are " + age + " years old");

        scanner.close();
    }
}
