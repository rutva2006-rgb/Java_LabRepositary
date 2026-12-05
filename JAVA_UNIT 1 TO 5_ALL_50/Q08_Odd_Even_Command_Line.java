public class Q08_Odd_Even_Command_Line {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Provide an integer argument");
            return;
        }
        int n = Integer.parseInt(args[0]);
        System.out.println(n % 2 == 0 ? "Even" : "Odd");
    }
}
