package Functions;

public class FunctionDemo {

    // Now the main function is acting as orchestrator
    public static void main(String[] args) {

        System.out.println("In main method");
        System.out.println("Good Morning From Abhi");     // If i need to use this line in multiple places i can create a function and call it. So it will be maintainable too.

        //Calling the greeting Method:
        greetUser();

        System.out.println("Method calling complete");
    }

    // Creating method For greeting
    public static void greetUser(){
        System.out.println("Good Morning From Abhi");
    }

}
