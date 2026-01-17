package EncapsulationAndInheritance.in.abhisoni2;

import EncapsulationAndInheritance.in.abhisoni.Car;
//import EncapsulationAndInheritance.in.abhisoni.Default;

public class DefualtTest {

    public static void main(String[] args) {

        Car car = new Car();
        car.color = "Red";
        car.model = "BMW";

        System.out.println(car);

        Car car2 = new Car("Black","BMW",1,500000);

        System.out.println(car2);

//        Default DDefault = new Default();    //Not a public class.
    }
}
