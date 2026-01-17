package Loops.BreakAndContinue;

public class BreakAndContinue {
    public static void main(String[] args) {

        System.out.println("Before Loop");

        for(int i=1; true; i++){
            if(i == 101){
                break;
            }
            System.out.println(i);
        }

        System.out.println("Out of the loop");
    }
}
