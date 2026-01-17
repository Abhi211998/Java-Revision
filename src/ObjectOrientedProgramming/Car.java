package ObjectOrientedProgramming;

public class Car {

    //These are properties/attributes/Instance Variables:

    int noOfWheels;
    String color;
    float maxSpeed;
    float currentFuelInLitres;
    int noOfSeats;
    static int noOfCarsSold;

    //Code Blocks:
    //(a). static Code Block->
    static {
        noOfCarsSold = 0;
        System.out.println("I am in static block");
    }

    //(b). Init Code Block->
    {
        noOfCarsSold++;
        System.out.println("Inside Init Code Block");
    }

    //Default Constructor:
    Car(){
        noOfWheels = 4;
        maxSpeed = 150;
        currentFuelInLitres = 5;
        noOfSeats = 5;
    }

    //Parametrised Constructor:
    Car(String color){
        noOfWheels = 4;
        maxSpeed = 150;
        currentFuelInLitres = 5;
        noOfSeats = 5;
        this.color = color;
    }

    //Instance Methods:

    public Car start(){
        if (currentFuelInLitres <= 0) {
            System.out.println("Car is out of fuel, cannot start");
        } else {
            System.out.println("Car is started");
        }
        return this;
    }

    public void drive() {
        currentFuelInLitres--;
        System.out.println("Car is driving");
    }

    //this Keyword is used to differentiate between current instance variable and local variable:
    public void addFuel(float currentFuelInLitres) {
        this.currentFuelInLitres += currentFuelInLitres;
    }

    public float getCurrentFuelLevel() {
        return currentFuelInLitres;
    }

    //
    @Override
    protected void finalize() throws Throwable {
        System.out.println("I am in finalize");
    }
}
