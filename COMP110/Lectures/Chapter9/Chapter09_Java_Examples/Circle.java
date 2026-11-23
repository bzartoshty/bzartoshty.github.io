// Lecture slides: 10, 11, 13, 18, 19, 47, 52, 73
/** A circle with a finite, nonnegative radius. */
public class Circle {
    private double radius = 1.0;
    private static int createdCount;

    public Circle() {
        this(1.0);
    }

    public Circle(double radius) {
        setRadius(radius);
        createdCount++;
    }

    public double getRadius() { return radius; }

    // Invalid values leave the current radius unchanged.
    // During construction, the initial radius is 1.0.
    public void setRadius(double radius) {
        if (radius >= 0 && radius <= Double.MAX_VALUE) {
            this.radius = radius;
        } else {
            System.out.println("Radius must be finite and nonnegative.");
        }
    }

    public double getArea() { return Math.PI * radius * radius; }
    public double getPerimeter() { return 2 * Math.PI * radius; }
    public static int getCreatedCount() { return createdCount; }
}
