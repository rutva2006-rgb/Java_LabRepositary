public class Q27_Throws_Keyword {

    static void checkAge(int age) throws ArithmeticException {
        if (age < 18) {
            throw new ArithmeticException("Not eligible");
        }
        System.out.println("Eligible to vote");
    }

    public static void main(String[] args) {
        try {
            checkAge(20);
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}