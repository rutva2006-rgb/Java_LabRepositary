import java.util.Scanner;

public class Q09_Student_Grade_If {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks (0-100): ");
        int m = sc.nextInt();
        if (m < 0 || m > 100)
            System.out.println("Invalid marks");
        else if (m >= 90)
            System.out.println("Grade A - Pass");
        else if (m >= 80)
            System.out.println("Grade B - Pass");
        else if (m >= 70)
            System.out.println("Grade C - Pass");
        else if (m >= 60)
            System.out.println("Grade D - Pass");
        else if (m >= 40)
            System.out.println("Grade E - Pass");
        else
            System.out.println("Fail");
        sc.close();
    }
}
