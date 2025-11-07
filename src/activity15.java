public class activity15 {
    public static void main(String[] args){

        // ternary operator ? = Return 1 of 2 values if a condition is true
        // variable = (condition) ? ifTrue : ifFalse

        /*
        int number = 7;

        String evenOrOdd = (number % 2 == 0) ? "EVEN" : "ODD";

        System.out.println(evenOrOdd);



        int time = 12;
        String militaryTime = (time < 12) ? "A.M" : "P.M";

        System.out.println(militaryTime);


         */
        int income = 30000;

        double taxRate = (income >= 40000) ? 0.25 : 0.15;

        System.out.println(taxRate);

    }
}