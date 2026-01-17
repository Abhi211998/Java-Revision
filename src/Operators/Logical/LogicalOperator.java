package Operators.Logical;

import java.util.Scanner;

public class LogicalOperator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to ticket discount calculator");
        System.out.println("Please enter your age: ");
        int age = sc.nextInt();

        System.out.println("Please enter youe gender(M/F): ");
        char gender = sc.next().charAt(0);

        if(age<5){
            System.out.println("Your discount is 75%");
        }
        else if (gender == 'F') {
            System.out.println("Your discuont is 50%");
        }
        else if(age > 60 && gender != 'F'){
            System.out.println("Your discount is 25%");
        }
        else{
            System.out.println("You have no discount");
        }
    }
}
