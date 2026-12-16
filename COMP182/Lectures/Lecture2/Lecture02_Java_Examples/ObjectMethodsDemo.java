/* COMP 182 Lecture 02: runnable ObjectMethodsDemo. Java 17+. */
import java.util.*;
public class ObjectMethodsDemo {
    public static void main(String[] args) {
        Object item = new String("COMP 182");
        System.out.println(item.toString());
        Object first = new String("Java"), second = new String("Java");
        System.out.println(first == second);
        System.out.println(first.equals(second));
        Rational a = new Rational(1, 2), b = new Rational(2, 4);
        System.out.println(a.equals(b));
        System.out.println(a.hashCode() == b.hashCode());
    }
}
