package Loops.BreakAndContinue;

public class BreakAndContinue2 {
    public static void main(String[] args) {

        for(int i=1; true; i++){

            if(i == 101){
                break;
            }

            if(i%2 != 0){
                continue;
            }

            System.out.println(i);
        }

        System.out.println("Out of the loop");
    }
}
