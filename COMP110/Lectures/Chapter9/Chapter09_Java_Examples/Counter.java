// Lecture slides: 95
/** The counter stays at Integer.MAX_VALUE when it cannot increase. */
public class Counter {
    private int count;

    public void increment() {
        if (count < Integer.MAX_VALUE) {
            count++;
        } else {
            System.out.println("Counter is already at its maximum.");
        }
    }

    public void reset() { count = 0; }
    public int getCount() { return count; }
}
