// Lecture slides: 87, 88
import java.util.Scanner;

/** Computes 1/1 + 1/2 + ... + 1/n for this exercise's 1 through 10 terms. */
public class SumRational {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter n (1 through 10): ");
        while (!input.hasNextInt()) {
            System.out.println("Please enter an integer.");
            return;
        }
        int n = input.nextInt();
        if (n < 1 || n > 10) {
            System.out.println("n must be from 1 through 10.");
            return;
        }
        Rational sum = new Rational();
        StringBuilder expression = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            if (i > 1) expression.append(" + ");
            Rational term = new Rational(1, i);
            expression.append(term);
            sum = sum.add(term);
        }
        System.out.println(expression + " = " + sum);
    }
}
