// Lecture slides: 59, 60
/** More array-of-object examples from the original Chapter 09 outline. */
public class CircleArrayAlgorithms {
    // Return null for an absent or empty array. Skip uninitialized slots.
    static Circle largest(Circle[] circles) {
        if (circles == null || circles.length == 0) return null;
        Circle best = null;
        for (int i = 0; i < circles.length; i++) {
            if (circles[i] != null && (best == null
                    || circles[i].getRadius() > best.getRadius())) {
                best = circles[i];
            }
        }
        return best;
    }

    // All elements must be initialized. Sort references by radius.
    static void selectionSort(Circle[] circles) {
        for (int i = 0; i < circles.length - 1; i++) {
            int smallest = i;
            for (int j = i + 1; j < circles.length; j++) {
                if (circles[j].getRadius() < circles[smallest].getRadius()) {
                    smallest = j;
                }
            }
            Circle temp = circles[i];
            circles[i] = circles[smallest];
            circles[smallest] = temp;
        }
    }

    public static void main(String[] args) {
        Circle[] circles = {new Circle(3), new Circle(1), new Circle(2)};
        Circle best = largest(circles);
        if (best != null) System.out.println("Largest radius: " + best.getRadius());
        selectionSort(circles);
        for (Circle circle : circles) System.out.println(circle.getRadius());
    }
}
