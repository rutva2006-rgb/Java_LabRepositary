import java.util.Scanner;

public class Q07_If_Condition {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        if (age >= 18)
            System.out.println("Eligible adult");
        else
            System.out.println("Minor");
        sc.close();
    }
}
