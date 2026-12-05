class Outer {
    private String msg = "Outer class data";

    class Inner {
        void show() {
            System.out.println(msg);
        }
    }
}

public class Q31_Inner_Class {
    public static void main(String[] args) {
        Outer o = new Outer();
        Outer.Inner i = o.new Inner();
        i.show();
    }
}
