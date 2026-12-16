/* COMP 182 Lecture 02: Rectangle. Java 17+. */
public class Rectangle extends GeometricObject {
    private final double width, height;
    Rectangle(double width, double height, String color) {
        super(color);
        if (!Double.isFinite(width) || !Double.isFinite(height) || width < 0 || height < 0)
            throw new IllegalArgumentException("dimensions");
        this.width = width; this.height = height;
    }
    @Override public double getArea() { return width * height; }
    @Override public double getPerimeter() { return 2 * (width + height); }
}
