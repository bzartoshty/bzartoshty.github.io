// Lecture slides: 89, 90, 91
import java.util.Scanner;

/** Reads small numerator/denominator pairs and prints the largest fraction. */
public class MaxRational {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive count, then fraction pairs: ");
        if (!input.hasNextInt()) {
            System.out.println("Please enter an integer count.");
            return;
        }
        int count = input.nextInt();
        if (count < 1) {
            System.out.println("Count must be positive.");
            return;
        }
        Rational best = new Rational();
        for (int i = 0; i < count; i++) {
            if (!input.hasNextInt()) {
                System.out.println("Expected an integer numerator.");
                return;
            }
            int numerator = input.nextInt();
            if (!input.hasNextInt()) {
                System.out.println("Expected an integer denominator.");
                return;
            }
            int denominator = input.nextInt();
            if (denominator == 0) {
                System.out.println("Denominator cannot be zero.");
                return;
            }
            Rational value = new Rational(numerator, denominator);
            if (i == 0 || value.compareTo(best) > 0) best = value;
        }
        System.out.println(best);
    }
}
