import java.util.Scanner;

public class activity7 {
    public void main (String[] args){

        //HYPOTENUSE c = Math.sqrt(a)

        Scanner scanner = new Scanner(System.in);

        double a;
        double b;
        double c;

        System.out.print("Enter the length of side A: ");
        a = scanner.nextDouble();

        System.out.print("Enter the length of side B: ");
        b = scanner.nextDouble();

        c = Math.sqrt(Math.pow(a,2) + Math.pow(b, 2));

        System.out.println("\nThe hypotenuse (side c) is: " + c+"cm");

        scanner.close();
    }
}
