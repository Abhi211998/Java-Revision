package ControlStatementMathAndString;

import java.util.Scanner;

public class DoWhileLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int age;
        do{
            System.out.println("Please enter your age");
            age = sc.nextInt();
        }
        while(age<0 || age>100);

        System.out.println("Ok Done!");
    }
}