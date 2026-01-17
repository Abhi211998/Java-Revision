package UserInputs;

import java.util.Scanner;

public class UserInput {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your age");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter your Name");
        String name = sc.nextLine();

        System.out.println("Your age is " + age + " Your Name is " + name);
    }
}
