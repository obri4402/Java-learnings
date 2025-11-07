public class activity9 {
    public static void main(String[] args){
        // printf() = is a method used to format output
        //%[flags][width][.precision][specifier-character]

        /*
        String name = "Joji";
        char firstLetter = 'J';
        int age = 9;
        double height = 60.5;
        boolean isEmployed = true;

        System.out.printf("Hello %s\n", name);
        System.out.printf("Your name is starts with letter %c\n", firstLetter);
        System.out.printf("Your age is %d\n", age); // d for integers
        System.out.printf("Your height is %.1fcm\n", height); //f for doubles
        System.out.printf("You're %b\n", isEmployed);


        // += output a plus
        // , = comma grouping separator (number separator ones, tens, hundreds, thousands)
        // ( = negative numbers are enclosed in ()
        // space = display a minus if negative, space is positive (good for aligning numbers)

        //.precision
        double price1 = 9.99;
        double price2 = 100.15;
        double price3 = -54.01;

        System.out.printf("% .1f\n", price1);
        System.out.printf("% .1f\n", price2);
        System.out.printf("% .1f\n", price3);

         */

        //width

        // 0 = zero padding
        // number = right justified padding
        // negative number = left justified padding

        int id1 = 1;
        int id2 = 23;
        int id3 = 456;
        int id4 = 7890;

        /*
        Padding with 4 digits

        System.out.printf("%04d\n", id1);
        System.out.printf("%04d\n", id2);
        System.out.printf("%04d\n", id3);
        System.out.printf("%04d\n", id4);

         */

        /*
        spaces on the left

        System.out.printf("%4d\n", id1);
        System.out.printf("%4d\n", id2);
        System.out.printf("%4d\n", id3);
        System.out.printf("%4d\n", id4);

         */

        /*

        left justified

        System.out.printf("%-4d\n", id1);
        System.out.printf("%-4d\n", id2);
        System.out.printf("%-4d\n", id3);
        System.out.printf("%-4d\n", id4);

         */
    }
}
