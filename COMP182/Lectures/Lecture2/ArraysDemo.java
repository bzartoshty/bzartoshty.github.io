/* COMP 182 Lecture 02: runnable ArraysDemo. Java 17+. */
import java.util.*;
public class ArraysDemo {
    public static void main(String[] args) {
        int[] values = {9, 2, 6};
        Arrays.sort(values);
        System.out.println(Arrays.toString(values));
        System.out.println(Arrays.binarySearch(values, 6));
    }
}
