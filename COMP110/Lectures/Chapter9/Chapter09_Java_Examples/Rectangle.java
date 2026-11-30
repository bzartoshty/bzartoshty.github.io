// Lecture slides: 36, 37, 38, 39, 40
/** Invalid dimensions keep their current value, initially 1.0. */
public class Rectangle {
    private double length = 1.0;
    private double width = 1.0;
   

    public Rectangle() { this(1.0, 1.0); }

    public Rectangle(double length, double width) {
        setLength(length);
        setWidth(width);
    }

    public double getLength() { return length; }
    public double getWidth() { return width; }

    public void setLength(double length) {
        if (length >= 0 && length <= Double.MAX_VALUE) {
            this.length = length;
        } else {
            System.out.println("Length must be finite and nonnegative.");
        }
    }

    public void setWidth(double width) {
        if (width >= 0 && width <= Double.MAX_VALUE) {
            this.width = width;
        } else {
            System.out.println("Width must be finite and nonnegative.");
        }
    }

    public double getArea() { return length * width; }
    public double getPerimeter() { return 2 * (length + width); }
}
