/* COMP 182 Lecture 02: Measurable. Java 17+. */
public interface Measurable {
    double area();
    default boolean hasArea() { return area() > 0; }
}
