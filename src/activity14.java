import java.util.Scanner;

public class activity14 {
    public static void main(String[] args) {

        // WEIGHT CONVERSION PROGRAM

        /*
        First declare a variable
        Second welcome message
        Third prompt for user choice
        Fourth option 1 convert lbs to kgs
        Fifth option 2 convert kgs to lbs
        else print not t a valid choice
         */

        Scanner scanner = new Scanner(System.in);

        double weight;
        double newWeight;
        int choice;

        System.out.println("Weight Conversion Program");
        System.out.println("1: Convert lbs to kgs \n2: Convert kgs to lbs");

        System.out.print("\nChoose an option: ");
        choice = scanner.nextInt();

        if (choice == 1) {
            System.out.print("Enter the weight in lbs: ");
            weight = scanner.nextDouble();
            newWeight = weight * 0.45359237;
            System.out.printf("The weight in kgs is: %.2fkg", newWeight);
        } else if (choice == 2) {
            System.out.print("Enter the weight in kgs: ");
            weight = scanner.nextDouble();
            newWeight = weight * 2.20462;
            System.out.printf("The weight in lbs is: %.2flbs", newWeight);
        }
        else {
            System.out.println("Not a valid choice");
        }
    }
}
