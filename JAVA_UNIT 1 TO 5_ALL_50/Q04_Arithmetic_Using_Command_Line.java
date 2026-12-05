public class Q04_Arithmetic_Using_Command_Line {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: ARITHMETIC operations");
            return;
        }
        double a = Double.parseDouble(args[0]), b = Double.parseDouble(args[1]);
        System.out.println("Addition = " + (a + b));
        System.out.println("Subtraction = " + (a - b));
        System.out.println("Multiplication = " + (a * b));
        if (b != 0)
            System.out.println("Division = " + (a / b));
        else
            System.out.println("Division: cannot divide by zero");
    }
}
