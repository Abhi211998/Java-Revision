package ControlStatementMathAndString;

public class ForEachLoop {
    public static void main(String[] args) {

        String[] array = {"Ram", "Shyam", "Sita", "Geeta", "Pipudi"};

        printArray(array);
    }

    public static void printArray(String[] arr){
        for(String s : arr){
            System.out.println(s);
        }
    }
}
