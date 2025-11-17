import java.util.Scanner;

public class MyMethod {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);

        System.out.print("What kind of dog do you have?\n");

        System.out.print("\nBreed: ");
        String breed = in.nextLine();

        System.out.print("Is he/she good? (True/False): ");
        boolean boi = in.nextBoolean();

        in.nextLine();

        System.out.print("What is the dog name: ");
        String name = in.nextLine();

        in.close();

        // Call the method and print the result
        System.out.println(dog(breed, name, boi));
    }

    static String dog(String breed, String name, boolean boi){
        if (boi){
            return "\nThe " + breed + " " + name + " is a good dog.";
        }
        else {
            return "\nThe " + breed + " " + name + " is a bad dog.";
        }
    }
}