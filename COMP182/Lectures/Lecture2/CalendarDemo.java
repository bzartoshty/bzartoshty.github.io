/* COMP 182 Lecture 02: runnable CalendarDemo. Java 17+. */
import java.util.*;
public class CalendarDemo {
    public static void main(String[] args) {
        Calendar date = new GregorianCalendar(2027, Calendar.MAY, 10);
        System.out.println(date.get(Calendar.YEAR));
        System.out.println(date.get(Calendar.MONTH));
        System.out.println(date.get(Calendar.DAY_OF_MONTH));
    }
}
