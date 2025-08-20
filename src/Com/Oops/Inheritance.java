package Com.Oops;

// Parent Class (Base Class)
class Vehicle {
    String brand;
    int wheels;

    void start() {
        System.out.println("Vehicle is starting...");
    }

    void stop() {
        System.out.println("Vehicle is stopping...");
    }
}

// Child Class (Car inherits Vehicle)
class Car extends Vehicle {
    int doors;

    void openTrunk() {
        System.out.println("Car trunk is opened.");
    }
}

// Child Class (Bike inherits Vehicle)
class Bike extends Vehicle {
    boolean hasCarrier;

    void doWheelie() {
        System.out.println("Bike is doing a wheelie!");
    }
}
public class Inheritance {
    public static void main(String[] args) {
        // Car Object
        Car myCar = new Car();
        myCar.brand = "Tesla";
        myCar.wheels = 4;
        myCar.doors = 4;
        myCar.start();        // inherited
        myCar.openTrunk();    // specific to Car
        myCar.stop();

        System.out.println();

        // Bike Object
        Bike myBike = new Bike();
        myBike.brand = "Yamaha";
        myBike.wheels = 2;
        myBike.hasCarrier = true;
        myBike.start();       // inherited
        myBike.doWheelie();   // specific to Bike
        myBike.stop();
    }
}
