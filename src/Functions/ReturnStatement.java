package Functions;

import java.util.Scanner;

public class ReturnStatement {

    public static void main(String[] args) {

        greet();

        int num1 = readNumber();
        int num2 = readNumber();

        System.out.println(Sum(num1, num2));
    }

    public static int readNumber(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter number");
        return sc.nextInt();
    }

    public static void greet(){
        System.out.println("Welcome to calculator");
    }

    public static int Sum(int num1, int num2){
        System.out.println("Sum of numbers is: ");
        return num1+num2;
    }
}
