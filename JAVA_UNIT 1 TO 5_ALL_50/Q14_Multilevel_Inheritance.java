class Grandparent {
    void one() {
        System.out.println("Grandparent");
    }
}

class Parent extends Grandparent {
    void two() {
        System.out.println("Parent");
    }
}

class Child extends Parent {
    void three() {
        System.out.println("Child");
    }
}

public class Q14_Multilevel_Inheritance {
    public static void main(String[] args) {
        Child c = new Child();
        c.one();
        c.two();
        c.three();
    }
}
