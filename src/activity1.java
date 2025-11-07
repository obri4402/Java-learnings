import java.util.Scanner;

public class activity1 {
    public static void main(String[] args){


        // Today's learning for getting an input to a user

        Scanner scanner = new Scanner(System.in);


        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        System.out.print("What is your gpa: ");
        double gpa = scanner.nextDouble();

        System.out.print("Are you a student? (true/false): ");
        boolean isStudent = scanner.nextBoolean();


        System.out.println("Hello, " + name + "\n" + "You're " + age + " years old :)");
        System.out.println("Your gpa is " + gpa);

        if (isStudent){
            System.out.println("You're enrolled!");
        }
        else {
            System.out.println("You're not enrolled :(");
        }


        scanner.close();
    }
}
