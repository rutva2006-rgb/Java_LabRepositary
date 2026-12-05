abstract class Vehicle {
    abstract void run();
}

class Bike extends Vehicle {
    @Override
    void run() {
        System.out.println("Bike runs");
    }
}

public class Q20_Abstract_Class_Method_Overriding {
    public static void main(String[] args) {
        Vehicle v = new Bike();
        v.run();
    }
}
