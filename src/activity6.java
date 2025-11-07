import java.util.Random;

public class activity6 {
    public static void main(String[]args){

        Random random = new Random();
        /*
        int num1;
        int num2;
        int num3;

        num1 = random.nextInt(1,10);
        num2 = random.nextInt(11,20);
        num3 = random.nextInt(21,30);

        System.out.println(num1);
        System.out.println(num2);
        System.out.println(num3);
*/

        boolean isHeads;

        isHeads = random.nextBoolean();

        if(isHeads){
            System.out.println("HEADS");
        }
        else {
            System.out.println("TAILS");
        }
    }
}
