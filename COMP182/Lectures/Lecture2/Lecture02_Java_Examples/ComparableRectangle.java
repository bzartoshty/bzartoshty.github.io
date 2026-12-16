/* COMP 182 Lecture 02: ComparableRectangle. Java 17+. */
public class ComparableRectangle extends Rectangle implements Comparable<ComparableRectangle> {
    ComparableRectangle(double w, double h) { super(w, h, "green"); }
    @Override public int compareTo(ComparableRectangle other) {
        return Double.compare(getArea(), other.getArea());
    }
}
