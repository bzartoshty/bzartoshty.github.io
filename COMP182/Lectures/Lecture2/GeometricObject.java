/* COMP 182 Lecture 02: GeometricObject. Java 17+. */
public abstract class GeometricObject {
    private final String color;
    protected GeometricObject(String color) { this.color = color; }
    public String getColor() { return color; }
    public abstract double getArea();
    public abstract double getPerimeter();
}
