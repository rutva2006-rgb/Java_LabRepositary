interface A {
    void showA();
}

interface B {
    void showB();
}

class AB implements A, B {
    public void showA() {
        System.out.println("rutva");
    }

    public void showB() {
        System.out.println("chauhan");
    }
}

public class Q13_Multiple_Inheritance_Interfaces {
    public static void main(String[] args) {
        AB x = new AB();
        x.showA();
        x.showB();
    }
}
