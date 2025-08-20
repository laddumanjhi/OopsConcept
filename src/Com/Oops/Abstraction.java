package Com.Oops;
// abstraact class
abstract class Vehicle1 {
    abstract void start();

    void stop() {
        System.out.println("Vehicle is stopping...");
    }
}

class Car1 extends Vehicle1 {
    void start() {
        System.out.println("Car starts with a key.");
    }
}

class Bike1 extends Vehicle1 {
    void start() {
        System.out.println("Bike starts with a kick or button.");
    }
}
// interface
interface Payment {
    void pay(int amount);
}

class CreditCardPayment implements Payment {
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using Credit Card.");
    }
}

class UpiPayment implements Payment {
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using UPI.");
    }
}
public class Abstraction {
    public static void main(String[] args) {
        // abstract class
        Vehicle1 v1 = new Car1();
        v1.start();
        v1.stop();

        Vehicle1 v2 = new Bike1();
        v2.start();
        v2.stop();

        // interface class
        Payment p1 = new CreditCardPayment();
        p1.pay(1000);

        Payment p2 = new UpiPayment();
        p2.pay(500);
    }
}
