/* COMP 182 Lecture 02: runnable GeometryDemo. Java 17+. */
import java.util.*;
public class GeometryDemo {
    public static void main(String[] args) {
        GeometricObject[] shapes = {new Circle(2, "blue"), new Rectangle(3, 4, "green")};
        for (GeometricObject shape : shapes) {
            System.out.println(shape.getColor());
            System.out.println(shape.getArea());
        }
        GeometricObject[] unfilled = new GeometricObject[10];
        System.out.println(unfilled[0]);
        try { new Circle(-1, "blue"); }
        catch (IllegalArgumentException ex) { System.out.println("Rejected negative radius"); }
    }
}
