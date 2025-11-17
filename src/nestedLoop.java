import java.util.Scanner;


public class nestedLoop {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        /*
        2D array or loop with a matrix
        Enter a # of rows
        Enter a # of columns
        Enter a symbol to use
        */

        int rows;
        int columns;
        char symbol;

        System.out.print("Enter the number of rows: ");
        rows = scanner.nextInt(); //number of rows (Horizontal)

        System.out.print("Enter the number of columns: ");
        columns = scanner.nextInt(); //number of columns (Vertical)

        System.out.print("Enter the symbol to use: ");
        symbol = scanner.next().charAt(0);

        for (int i = 0; i < rows; i++){
            for(int j = 0; j < columns; j++){
                System.out.print(symbol + " ");
            }
            System.out.println();
        }
        scanner.close();

    }
}
