package ObjectOrientedProgramming;

public class Driver {

    String name;
    String dateOfLicense;
    int age;

    static int minAgeForDriving = 18;


    public boolean isAllowedToDrive(){

        //We can access a static variable in a non-static method/block:
        return this.age >= minAgeForDriving;
    }

    public static void main(String[] args) {

        //Declaring an Object of class Car:
        Car myCar = new Car();

        //Using object:
        myCar.drive();
        System.out.println(myCar.getCurrentFuelLevel());
        System.out.println(myCar.noOfSeats);
        System.out.println(myCar.noOfWheels);

        System.out.println("--------------------------------------------");

        //this Keyword usage(Method chaining, ):

        Car swift = new Car();

        swift.addFuel(6);
        swift.start().drive();

        //Non-Static variable name cannot be called directly wihtout creating object:
        Driver myDriver = new Driver();
        myDriver.name = "Abhishek";

        //Here we can use this as it is a static member:
        System.out.println(minAgeForDriving);

        //For parametrised constructor:
        Car myCar2 = new Car("black");
        System.out.println(myCar2.color);;
    }
}
