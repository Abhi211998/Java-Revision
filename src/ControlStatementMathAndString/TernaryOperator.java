package ControlStatementMathAndString;

import java.util.Scanner;

public class TernaryOperator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to number checker");
        System.out.println("Enter the first number:");
        int num1 = sc.nextInt();
        System.out.println("Enter the second number:");
        int num2 = sc.nextInt();

        //Using ternary Operator (condition ? expression1 : expression2):

        int greaterNumber = num1 > num2 ? num1 : num2;
        System.out.println(greaterNumber);
    }

}

