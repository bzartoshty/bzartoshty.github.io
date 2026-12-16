/* COMP 182 Lecture 02: Scores. Java 17+. */
public class Scores implements Cloneable {
    private int[] values = {1, 2};
    public int get(int i) { return values[i]; }
    public void set(int i, int value) { values[i] = value; }
    @Override public Scores clone() {
        try {
            Scores copy = (Scores) super.clone();
            copy.values = values.clone();
            return copy;
        } catch (CloneNotSupportedException ex) { throw new AssertionError(ex); }
    }
}
