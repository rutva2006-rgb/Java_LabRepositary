public class Q23_Arithmetic_Exception {
    public static void main(String[] args) {
        try {
            int result = 25 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic exception: " + e.getMessage());
        }
    }
}
