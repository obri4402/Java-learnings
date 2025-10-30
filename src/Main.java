public class Main {

    public static void main(String[] args){

        /* This is my first java program
            October 10, 2025
         */

        /*
        System.out.print("I like pizza!\n");
        System.out.print("It's really good!\n");
        System.out.print("Angel's Pizza");
        */

        //1. declaration

        // whole number
        int age = 18;
        int year = 2025;
        int quantity = 1;

        //decimal
        double price = 19;
        double gpa = 1.3;
        double temperature = -12.2;

        //symbol
        char grade = 'A';
        char symbol = '!';
        char currency = '$';

        //true or false
        boolean isStudent = true;
        boolean forSale = true;
        boolean isOnline = true;

        String name = "Aubrey";
        String food = "Chicken!";
        String email = "aubreylnastor@gmail.com";
        String car = "Nissan Patrol";
        String color = "Green & Black";

        System.out.println("Hello my name is " + name + "\n" + "My favorite food is " + food + "\n" + "My email is " + email + "\n" + "My dream car is " + car + "\n" + "My favorite colors are " + color);

        if(forSale) {
            System.out.println("Your dream car " + car + " is for sale");
        }
        else{
            System.out.println("The " + car + " is not for sale");
        }

        /*
        This is how you write in a boolean condition

        if(isStudent){
            System.out.println("You are a Student!");
        }
        else{
            System.out.println("You are not a Student!");
        }

         */
    }
}
