// Lecture slides: 92, 93, 94
import java.util.Scanner;

/** Reads a count, then numerator/denominator pairs, and finds the maximum. */
public class MaxRational {
    // Classroom input bound keeps every input fraction representable as ints.
    static Rational readRational(Scanner input) {
        if (!input.hasNextInt()) {
            System.out.println("Expected an integer numerator.");
            return null;
        }
        int n = input.nextInt();
        if (!input.hasNextInt()) {
            System.out.println("Expected an integer denominator.");
            return null;
        }
        int d = input.nextInt();
        if (n < -1000000 || n > 1000000
                || d < -1000000 || d > 1000000 || d == 0) {
            System.out.println("Use values from -1000000 to 1000000 and a nonzero denominator.");
            return null;
        }
        return new Rational(n, d);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter count (1 through 1000), then fraction pairs: ");
        if (!input.hasNextInt()) {
            System.out.println("Please enter an integer count.");
            return;
        }
        int count = input.nextInt();
        if (count < 1 || count > 1000) {
            System.out.println("Count must be from 1 through 1000.");
            return;
        }
        Rational best = readRational(input);
        if (best == null) return;
        for (int i = 1; i < count; i++) {
            Rational value = readRational(input);
            if (value == null) return;
            if (value.compareTo(best) > 0) best = value;
        }
        System.out.println(best);
    }
}
