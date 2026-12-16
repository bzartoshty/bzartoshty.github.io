/* COMP 182 Lecture 02: runnable ComparableDemo. Java 17+. */
import java.util.*;
public class ComparableDemo {
    public static void main(String[] args) {
        ComparableRectangle[] rectangles = {
            new ComparableRectangle(3, 4), new ComparableRectangle(1, 1), new ComparableRectangle(2, 3)
        };
        Arrays.sort(rectangles);
        for (ComparableRectangle rectangle : rectangles) System.out.println(rectangle.getArea());
    }
}
