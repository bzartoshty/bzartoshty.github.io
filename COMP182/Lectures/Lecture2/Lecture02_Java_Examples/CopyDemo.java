/* COMP 182 Lecture 02: runnable CopyDemo. Java 17+. */
import java.util.*;
public class CopyDemo {
    public static void main(String[] args) {
        Scores first = new Scores(); Scores alias = first;
        Scores second = first.clone();
        first.set(0, 9);
        System.out.println(first == alias);
        System.out.println(alias.get(0));
        System.out.println(first == second);
        System.out.println(second.get(0));
    }
}
