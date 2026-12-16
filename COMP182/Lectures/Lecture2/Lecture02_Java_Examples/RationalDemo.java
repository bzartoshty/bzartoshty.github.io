/* COMP 182 Lecture 02: runnable RationalDemo. Java 17+. */
import java.util.*;
public class RationalDemo {
    public static void main(String[] args) {
        Rational a = new Rational(1, 2), b = new Rational(1, 3);
        System.out.println(new Rational(2, 4));
        System.out.println(new Rational(-2, -4));
        System.out.println(new Rational(0, -5));
        System.out.println(a.add(b));
        System.out.println(a.subtract(b));
        System.out.println(a.multiply(b));
        System.out.println(a.divide(b));
        System.out.println(new Rational(-3, 2).intValue());
        System.out.println(a.equals(new Rational(2, 4)));
        System.out.println(a.compareTo(new Rational(2, 4)));
        try { new Rational(1, 0); }
        catch (IllegalArgumentException ex) { System.out.println("Rejected zero denominator"); }
    }
}
