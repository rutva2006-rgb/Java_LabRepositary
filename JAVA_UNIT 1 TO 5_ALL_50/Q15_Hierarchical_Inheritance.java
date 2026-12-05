class Base {
    void display() {
        System.out.println("Base class");
    }
}

class ChildOne extends Base {
    void one() {
        System.out.println("Child one");
    }
}

class ChildTwo extends Base {
    void two() {
        System.out.println("Child two");
    }
}

public class Q15_Hierarchical_Inheritance {
    public static void main(String[] args) {
        ChildOne a = new ChildOne();
        ChildTwo b = new ChildTwo();
        a.display();
        a.one();
        b.display();
        b.two();
    }
}
