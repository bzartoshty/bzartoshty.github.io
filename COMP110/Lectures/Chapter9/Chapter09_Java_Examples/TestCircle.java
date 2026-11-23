// Lecture slides: 20
import java.util.Scanner;

/** Checks console input before creating a Circle. */
public class TestCircle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the radius of the circle: ");
        if (!input.hasNextDouble()) {
            System.out.println("Please enter a number.");
            return;
        }
        double radius = input.nextDouble();
        if (!(radius >= 0 && radius <= Double.MAX_VALUE)) {
            System.out.println("Radius must be finite and nonnegative.");
            return;
        }
        Circle circle = new Circle(radius);
        System.out.println(circle.getRadius());
        System.out.printf(java.util.Locale.US, "Area: %.2f%n", circle.getArea());
        circle.setRadius(3.0);
        System.out.println(circle.getRadius());
        // circle.radius = -1; // Private field: does not compile.
    }
}
