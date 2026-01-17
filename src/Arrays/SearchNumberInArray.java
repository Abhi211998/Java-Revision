package Arrays;

import java.util.Scanner;

public class SearchNumberInArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr = {1,2,3,4,5,6,7,8,9};

        int index = 0;
        while(index<arr.length){
            System.out.println(arr[index]);
            index++;
        }

        System.out.println("Enter the number to be found from the Array");
        int input = sc.nextInt();

        if(isFound(arr,input)){
            System.out.println("Number is found in array");
        }else{
            System.out.println("Number is not present in the Array");
        };
    }

    //Method for Array Travesrsal/Searching:

    public static boolean isFound(int[] arr, int input){

        for(int i=0; i<arr.length; i++){
            if(arr[i] == input){
                return true;
            }
        }
        return false;
    }
}
