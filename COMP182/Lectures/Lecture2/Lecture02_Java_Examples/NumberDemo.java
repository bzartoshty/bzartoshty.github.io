/* COMP 182 Lecture 02: runnable NumberDemo. Java 17+. */
import java.util.*;
public class NumberDemo {
    public static void main(String[] args) {
        Number[] values = {Integer.valueOf(3), Double.valueOf(2.5)};
        double total = 0;
        for (Number value : values) total += value.doubleValue();
        System.out.println(total);
    }
}
