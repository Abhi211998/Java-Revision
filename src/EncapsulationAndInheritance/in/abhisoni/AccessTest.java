package EncapsulationAndInheritance.in.abhisoni;

public class AccessTest {

    public static void main(String[] args) {

        Car car = new Car();
        car.color = "Red";
        car.model = "BMW";

        System.out.println(car);

        Car car2 = new Car("Black","BMW",1,500000);

        System.out.println(car2);

        Default ddfault = new Default();

    }
}
