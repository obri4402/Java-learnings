
import java.util.Arrays;

public class smplArray {

    public static void main(String[] args){

        String[] fruits = {"Apple", "Orange", "Banana", "Coconut"};


        /*
        fruits[0] = "Pineapple"; - you can chance the value of index 0
        int numOfFruits = fruits.length; - printing the number of arrays
        for (int i = 0; i < fruits.length; i++){
            System.out.print(fruits[i] + " ");
        }
         */
        //Arrays.sort(fruits);
        Arrays.fill(fruits, "Pineapple");

        //For-each Loop
        for(String fruit : fruits){
            System.out.println(fruit);
        }
    }
}
