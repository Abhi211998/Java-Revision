package Recursion;

import java.util.Scanner;

public class FactorialByRecursion {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number to be factorialized");

        int num = sc.nextInt();
        long fact = factorialRecursive(num);
        long factIterative = factorialIterative(num);

        System.out.println("Factorial of your number through recursive method is: " + fact);
        System.out.println("Factorial of your number through iterative method is: " + factIterative);
    }

    public static long factorialRecursive(int num){

        if(num == 1){
            return 1;
        }
        return num*factorialRecursive(num-1);
    }

    public static long factorialIterative(int num){

        long result = 1;

        for(int i=num; i>0; i--){
            result = result*i;
        }
        return result;
    }
}
