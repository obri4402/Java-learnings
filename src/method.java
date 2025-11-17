import java.util.Scanner;

public class method {
    public static void main (String[] args){

        //method = a block of reusable code that is executed when called ()
        Scanner scanner = new Scanner(System.in);

        //the variable is an argument
        /*
        double result = square(3);
        System.out.println(result);


        System.out.println(square(3));
        System.out.println(cube(3));
        Scanner scanner = new Scanner(System.in);



        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your first name: ");
        String name = scanner.nextLine();

        System.out.print("Enter your last name: ");
        String last = scanner.nextLine();

        String fullName = getFullName("\n" + name, last);
        System.out.println(fullName);

         */
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        if(ageCheck(age)){
            System.out.println("Sign up now!");

        }
        else {
            System.out.println("You need consent to sign up");
        }


    }
    static  void happyBirthday(String name, int age){ //String name is the parameter
        System.out.println("Happy Birthday to you!");
        System.out.printf("Happy Birthday to dear %s!\n", name);
        System.out.printf("You are %d years old!\n", age);
        System.out.println("Happy Birthday to you!\n");
    }
    static double square(double number){
        return number * number;
    }
    static double cube (double number) {
        return number * number * number;
    }
    static String getFullName(String first, String last){
        return first + " " + last;
    }
    static boolean ageCheck(int age){
        if (age >= 18){
            return true;
        }
        else {
            return false;
        }
    }

}
