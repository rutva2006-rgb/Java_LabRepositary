interface FirstInterface {
    void first();
}

interface SecondInterface extends FirstInterface {
    void second();
}

class InterfaceDemo implements SecondInterface {
    public void first() {
        System.out.println("First method");
    }

    public void second() {
        System.out.println("Second method");
    }
}

public class Q12_Extend_Interface {
    public static void main(String[] args) {
        InterfaceDemo d = new InterfaceDemo();
        d.first();
        d.second();
    }
}
