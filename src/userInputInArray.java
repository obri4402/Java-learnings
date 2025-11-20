import java.util.Scanner;

public class userInputInArray {

    public static void main(String[] args){

        //Arrays input exercise

        Scanner scanner = new Scanner(System.in);
        String[] foods;
        int size;

        System.out.print("How many foods do you want?: ");// size of an array of food (how many food that customer wants)
        size = scanner.nextInt();//users input
        scanner.nextLine();

        foods = new String[size]; //getting the size of array

        for (int i = 0; i < foods.length; i++){
            System.out.print("Enter a food: ");
            foods[i] = scanner.nextLine();
        }
        for (String food : foods){
            System.out.println("\n"+food);
        }


        scanner.close();
    }
}
