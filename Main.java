import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


        /*
        Question 1:
         */

        smallest();

        /*
        Question 2:
         */

        checkPositiveOrNegativeOrZero();

        /*
        Question 3:
         */

        validPassword();




    }
    public static void smallest (){
        Scanner input = new Scanner(System.in);

        System.out.println("Input the first number: ");
        double number1 = input.nextDouble();
        System.out.println("Input the second number: ");
        double number2 = input.nextDouble();
        System.out.println("Input the third number: ");
        double number3 = input.nextDouble();
        double smallestNumber = Math.min(Math.min(number1,number2),number3);
        System.out.println("The smallest value is "+smallestNumber);

    }


    public static void checkPositiveOrNegativeOrZero (){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your number: ");
        double number1 = input.nextDouble();
        if (number1 == 0){
            System.out.println("That's zero number");
        }
        else if (number1 <0){
            System.out.println("That's negative number");
        }
        else System.out.println("That's positive number");
    }
    public static void validPassword(){
        Scanner input = new Scanner(System.in);
        System.out.println("1. A password must have at least eight characters.\n" +
                "2. A password consists of only letters and digits.\n" +
                "3. A password must contain at least two digits\n" +
                "Input a password (You are agreeing to the above Terms and Conditions.):");
        String password = "";
        while (!password.matches("[a-zA-Z0-9]+") && password.length() < 8 && !password.matches("\\d{2}") ){
             password = input.nextLine();
            System.out.println("invalid password, try again");
            password = input.nextLine();

        }
        System.out.println("Password is valid: "+password);



    }


}
