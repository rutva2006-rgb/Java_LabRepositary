public class Q29_Exception_Propagation {
    static void third() {
        int x = 5 / 0;
    }

    static void second() {
        third();
    }

    static void first() {
        second();
    }

    public static void main(String[] args) {
        try {
            first();
        } catch (ArithmeticException e) {
            System.out.println("Exception propagated: " + e);
        }
    }
}
