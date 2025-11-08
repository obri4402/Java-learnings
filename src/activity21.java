import java.util.Scanner;

public class activity21 {
    public static void main(String[] args) throws InterruptedException {

        //for loop = execute some code a certain amount of times
        // and it depends to set counts of execution or the input of the user
        //limited amount of time

        Scanner scanner = new Scanner(System.in);

        System.out.println("How many seconds to countdown from?: ");
        int start = scanner.nextInt();

         for (int i = start; i > 0; i--){
             System.out.println(i);
             Thread.sleep(1000);
         }
        System.out.println("HAPPY NEW YEAR!");
    }
}
