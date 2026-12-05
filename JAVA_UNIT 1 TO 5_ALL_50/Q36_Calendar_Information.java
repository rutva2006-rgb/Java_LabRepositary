import java.util.Calendar;

public class Q36_Calendar_Information {
    public static void main(String[] args) {
        Calendar c = Calendar.getInstance();
        System.out.println("Year: " + c.get(Calendar.YEAR));
        System.out.println("Month: " + (c.get(Calendar.MONTH) + 1));
        System.out.println("Day: " + c.get(Calendar.DAY_OF_MONTH));
        System.out.println("Day of week: " + c.get(Calendar.DAY_OF_WEEK));
        System.out.println("Day of year: " + c.get(Calendar.DAY_OF_YEAR));
    }
}
