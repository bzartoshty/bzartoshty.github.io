/* COMP 182 Lecture 02: runnable EncapsulationDemo. Java 17+. */
import java.util.*;
public class EncapsulationDemo {
    static class Counter {
        private int value;
        public void increment() { value++; }
        public int getValue() { return value; }
    }
    public static void main(String[] args) {
        Counter counter = new Counter(); counter.increment(); System.out.println(counter.getValue());
        final int[] values = {1, 2}; values[0] = 9;
        System.out.println(Arrays.toString(values));
    }
}
