/* COMP 182 Lecture 02: Plot. Java 17+. */
public class Plot implements Measurable {
    private final double squareMeters;
    Plot(double squareMeters) {
        if (!Double.isFinite(squareMeters) || squareMeters < 0) throw new IllegalArgumentException("area");
        this.squareMeters = squareMeters;
    }
    @Override public double area() { return squareMeters; }
}
