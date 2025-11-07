import java.util.Scanner;

public class reverseName {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a name: ");
        String name = scanner.nextLine();

        String reverseStr = "";

        for (int i = name.length() - 1; i >= 0; i--) {
            reverseStr += name.charAt(i);
        }

        System.out.println("Your name is " + name + " and the reverse of it is " + reverseStr);
    }
}