package Loops.WhileLoop;

import java.util.Scanner;

public class InputUsingWhileLoop {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int i=1;

        while(i<=3){

            int inp = sc.nextInt();
            System.out.println("Number is: " + inp);
            i++;
        }
    }
}
