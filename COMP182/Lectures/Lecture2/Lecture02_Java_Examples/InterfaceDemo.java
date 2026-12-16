/* COMP 182 Lecture 02: runnable InterfaceDemo. Java 17+. */
import java.util.*;
public class InterfaceDemo {
    public static void main(String[] args) {
        Measurable m = new Plot(50);
        System.out.println(m.area());
        System.out.println(m.hasArea());
        System.out.println(new Plot(0).hasArea());
        System.out.println(new Both().label());
    }
}
