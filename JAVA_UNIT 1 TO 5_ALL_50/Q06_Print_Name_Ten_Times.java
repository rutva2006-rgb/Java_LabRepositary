import java.util.Scanner;

public class Q06_Print_Name_Ten_Times {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        for (int i = 1; i <= 10; i++)
            System.out.println(i + ". " + name);
        sc.close();
    }
}
