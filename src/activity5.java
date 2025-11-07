import java.util.Scanner;

public class activity5 {
    public static void main(String[]args){
        //IF STATEMENT = performs a block of code if its condition is true

        Scanner scanner = new Scanner(System.in);

        String name;
        int age;
        boolean isStudent;

        System.out.print("Enter your name: ");
        name = scanner.nextLine();

        System.out.print("Enter your age: ");
        age = scanner.nextInt();

        System.out.print("Are you a student? (true/false): ");
        isStudent = scanner.nextBoolean();

        //CONDITION FOR NAME
        if(name.isEmpty()){
            System.out.println("You didn't enter your name");
        }
        else{
            System.out.println("\nHello " + name + "!");
        }

        //CONDITION FOR AGE
        if (age >= 65) {
            System.out.println("You are a senior citizen");
        }
        else if(age >= 18){
            System.out.println("You are an adult");
        }

        else if(age < 0){
            System.out.println("You haven't been born yet");
        }
        else if(age == 0){
            System.out.println("You re a baby");
        }
        else{
            System.out.println("You are a child");

        }

        //CONDITION FOR STUDENT
        if(isStudent){
            System.out.println("You're a student");
        }
        else {
            System.out.print("You're not a student");
        }
        scanner.close();
    }
}
