import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Q35_Date_Format {
    public static void main(String[] args) {
        LocalDate d = LocalDate.now();
        System.out.println(d.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
        System.out.println(d.format(DateTimeFormatter.ofPattern("MMMM dd, yyyy")));
        System.out.println(d.format(DateTimeFormatter.ofPattern("yyyy/MM/dd")));
    }
}
