import java.util.Scanner;

public class activity13 {
    public static void main(String[]args){

        //.substring() = A method used to extract a portion of a string
        //               .substring(start, end)
        //                it's always starts at 0

        Scanner scanner = new Scanner(System.in);

        String email;
        String username;
        String domain;

        System.out.println("Enter your email: ");
        email = scanner.nextLine();

        if(email.contains("@")){
            username = email.substring(0, email.indexOf("@"));
            domain = email.substring(email.indexOf("@") + 1);


            System.out.println("\n"+username);
            System.out.println(domain);
        }
        else {
            System.out.println("You don't have an email yet");
        }


        scanner.close();

        //how to right a code if the user not input their email
    }
}
