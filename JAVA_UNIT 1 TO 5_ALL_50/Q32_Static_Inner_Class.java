class OuterStatic {
    static class InnerStatic {
        void show() {
            System.out.println("Static nested class");
        }
    }
}

public class Q32_Static_Inner_Class {
    public static void main(String[] args) {
        OuterStatic.InnerStatic i = new OuterStatic.InnerStatic();
        i.show();
    }
}
