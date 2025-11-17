import java.util.Scanner;

public class ArraySearch {
    public static void main(String[] args){


        Scanner scanner = new Scanner(System.in);

        int[] numbers = {1, 6, 2, 4, 5, 9};
        String[] fruits = {"Orange", "Apple", "Banana", "Pineapple"};
        boolean isFound = false;


        System.out.print("Enter a fruit to search for: ");
        String target = scanner.nextLine();

        for (int i = 0; i < fruits.length; i++){
            if (fruits[i].equals(target)){
                System.out.println("Element found at index: " + i);
                isFound = true;
                break;
            }
        }
        if (!isFound){
            System.out.println("Element not found in the array");
        }
        scanner.close();

    }
}
