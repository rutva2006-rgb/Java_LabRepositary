import java.util.Scanner;

public class Q05_Input_Using_Scanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter integer: ");
        int n = sc.nextInt();
        System.out.print("Enter decimal: ");
        double d = sc.nextDouble();
        sc.nextLine();
        System.out.print("Enter text: ");
        String s = sc.nextLine();
        System.out.println("Integer: " + n + " Decimal: " + d + " Text: " + s);
        sc.close();
    }
}
