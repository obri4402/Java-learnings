import java.util.Random;
import java.util.Scanner;

public class SlotMachine {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        //DECLARE VARIABLE
        int balance = 100;
        int bet;
        int payout;
        String[] row;
        String playAgain;

        //DISPLAY WELCOME MESSAGE
        System.out.println("Welcome to slot machine!");
        System.out.println("Symbols: 🍔, 🍕, 🌭, 🍟");



        //PLAY IF BALANCE > 0
        while (balance > 0){
            System.out.println("\nCurrent balance: $" + balance);

            //ENTER BET AMOUNT
            System.out.print("Place your bet amount: ");
            bet = scanner.nextInt();
            scanner.nextLine();

            //VERIFY IF BET > BALANCE
            if (bet > balance){
                System.out.println("INSUFFICIENT FUNDS");
                continue;
            }

            //VERIFY IF BET > 0
            else if (bet <= 0) {
                System.out.println("Bet must be greater than 0");
            }
            //SUBTRACT BET FROM BALANCE
            else {
                balance -= bet;
                System.out.println("\nBalance is $" + balance);
                System.out.println("-----------------");
            }
            // SPIN ROW
            System.out.println("Spinning...");
            row = spinRow();
            printRow(row);
            payout = getPayout(row, bet);

            if (payout > 0){
                System.out.println("You won $: " + payout);
                balance += payout;
            }
            else {
                System.out.println("-------------------------");
                System.out.println("Sorry you lost this round");
            }
            //ASK PLAY AGAIN
            System.out.print("Do you want to play again? (yes/no): ");
            playAgain = scanner.nextLine().toLowerCase();

            if(!playAgain.equals("yes")){
                break;
            }
        }
        //EXIT MESSAGE
        System.out.println("\n----------------------");
        System.out.println("Thank you for playing!");

        scanner.close();
    }
    static String[] spinRow(){

        String[] symbols = {"🍔", "🍕", "🌭", "🍟"};
        String[] row = new String[3];
        Random random = new Random();

        for (int i = 0; i < 3; i++){
            row[i] = (symbols[random.nextInt(symbols.length)]);
        }

        return row;
    }
    // PRINT ROW
    static void printRow(String[] row){
        System.out.println(" " + String.join(" | ", row));
    }
    //GET PAYOUT
    static int getPayout(String[] row, int bet){

        if (row[0].equals(row[1]) && row[1].equals(row[2])){
            return switch (row[0]){
                case "🍔" -> bet * 3;
                case "🍕" -> bet * 4;
                case "🌭" -> bet * 5;
                case "🍟" -> bet * 10;
                default -> 0;

            };
        }
        else if (row[0].equals(row[1])){
            return switch (row[0]){
                case "🍔" -> bet * 2;
                case "🍕" -> bet * 3;
                case "🌭" -> bet * 4;
                case "🍟" -> bet * 10;
                default -> 0;

            };
        }
        else if (row[1].equals(row[2])){
            return switch (row[1]){
                case "🍔" -> bet * 2;
                case "🍕" -> bet * 3;
                case "🌭" -> bet * 4;
                case "🍟" -> bet * 10;
                default -> 0;

            };
        }
        return 0;
    }
}
