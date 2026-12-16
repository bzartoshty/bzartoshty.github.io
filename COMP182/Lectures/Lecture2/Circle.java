/* COMP 182 Lecture 02: Circle. Java 17+. */
public class Circle extends GeometricObject {
    private final double radius;
    Circle(double radius, String color) {
        super(color);
        if (!Double.isFinite(radius) || radius < 0) throw new IllegalArgumentException("radius");
        this.radius = radius;
    }
    @Override public double getArea() { return Math.PI * radius * radius; }
    @Override public double getPerimeter() { return 2 * Math.PI * radius; }
}
