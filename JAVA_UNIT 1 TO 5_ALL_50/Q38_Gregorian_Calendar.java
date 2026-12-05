import java.util.GregorianCalendar;

public class Q38_Gregorian_Calendar {
    public static void main(String[] args) {
        GregorianCalendar g = new GregorianCalendar();
        System.out.println("Date: " + g.get(GregorianCalendar.DAY_OF_MONTH) + "/" + (g.get(GregorianCalendar.MONTH) + 1)
                + "/" + g.get(GregorianCalendar.YEAR));
        System.out.println("Time: " + g.get(GregorianCalendar.HOUR_OF_DAY) + ":" + g.get(GregorianCalendar.MINUTE) + ":"
                + g.get(GregorianCalendar.SECOND));
        System.out.println("Leap year? " + g.isLeapYear(g.get(GregorianCalendar.YEAR)));
    }
}
