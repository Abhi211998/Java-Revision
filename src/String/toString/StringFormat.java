package String.toString;

public class StringFormat {

    public static void main(String[] args) {

        int marks = 45;
        String name = "Abhishek";

        System.out.println("Hello" + " Abhishek" + "! Your marks are: " + marks);

        System.out.printf("Hello %s! your marks are: %d",name,marks);
    }
}
