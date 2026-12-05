import java.time.*;
import java.util.Scanner;

public class Q37_Countdown_To_Date {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter target date-time (yyyy-MM-dd HH:mm): ");
        String input = sc.nextLine();
        LocalDateTime target = LocalDateTime.parse(input.replace(" ", "T"));
        Duration d = Duration.between(LocalDateTime.now(), target);
        if (d.isNegative())
            System.out.println("Target date/time has passed.");
        else
            System.out.println(d.toDays() + " days, " + d.toHoursPart() + " hours, " + d.toMinutesPart() + " minutes, "
                    + d.toSecondsPart() + " seconds remaining.");
        sc.close();
    }
}
