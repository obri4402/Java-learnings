import java.util.Scanner;

public class activity16 {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        double temp;
        double newTemp;
        String unit;

        System.out.print("Enter the temperature: ");
        temp = scanner.nextDouble();

        //Asking for conversion
        System.out.print("Convert to Celsius or Fahrenheit? (C or F): ");
        unit = scanner.next().toUpperCase();

        // (condition) ? true : false
        //(temp - 32) * 5 / 9 - formula for Celsius
        //(temp * 5 / 9) + 32 - formula for Fahrenheit
        newTemp = (unit.equals("C")) ? (temp - 32) * 5/9 : (temp * 5 / 9) + 32;

        System.out.printf("%.1f°%s", newTemp, unit);

        scanner.close();
    }
}
