package Revision;

import java.util.Scanner;

public class JavaRevision {

    public static void main(String[] args) {

        int[] arr = new int[5];

        insertIntoArray(arr);
        //Assign values in array:

    }

    //Insert data into array:
    public static void insertIntoArray(int[] arr){
        Scanner sc = new Scanner(System.in);

        //Assign value to array:
        for(int i=0; i<arr.length; i++){
                arr[i] = sc.nextInt();
        }
    }
}
