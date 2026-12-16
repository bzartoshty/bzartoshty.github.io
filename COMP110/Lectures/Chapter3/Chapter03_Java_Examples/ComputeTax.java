// Slides 39, 40, 41, 42, 43 in Chapter03_Selections_Enhanced.pptx
import java.util.Locale;
import java.util.Scanner;

/** COMP 110, Revel 3.9. Historical 2009 textbook tax brackets.
 * These are not current rates. Status: 0 single, 1 joint, 2 separate, 3 head.
 * Inputs: a supported status and nonnegative finite taxable income in dollars.
 */
public class ComputeTax {
    public static double computeTax(int status, double income) {
        if (!Double.isFinite(income) || income < 0) {
            throw new IllegalArgumentException("Income must be nonnegative and finite");
        }
        double b1, b2, b3, b4, b5;
        if (status == 0) {
            b1 = 8350; b2 = 33950; b3 = 82250; b4 = 171550; b5 = 372950;
        } else if (status == 1) {
            b1 = 16700; b2 = 67900; b3 = 137050; b4 = 208850; b5 = 372950;
        } else if (status == 2) {
            b1 = 8350; b2 = 33950; b3 = 68525; b4 = 104425; b5 = 186475;
        } else if (status == 3) {
            b1 = 11950; b2 = 45500; b3 = 117450; b4 = 190200; b5 = 372950;
        } else {
            throw new IllegalArgumentException("Status must be 0, 1, 2, or 3");
        }
        double tax;
        if (income <= b1) {
            tax = income * 0.10;
        } else if (income <= b2) {
            tax = b1 * 0.10 + (income - b1) * 0.15;
        } else if (income <= b3) {
            tax = b1 * 0.10 + (b2 - b1) * 0.15 + (income - b2) * 0.25;
        } else if (income <= b4) {
            tax = b1 * 0.10 + (b2 - b1) * 0.15 + (b3 - b2) * 0.25
                    + (income - b3) * 0.28;
        } else if (income <= b5) {
            tax = b1 * 0.10 + (b2 - b1) * 0.15 + (b3 - b2) * 0.25
                    + (b4 - b3) * 0.28 + (income - b4) * 0.33;
        } else {
            tax = b1 * 0.10 + (b2 - b1) * 0.15 + (b3 - b2) * 0.25
                    + (b4 - b3) * 0.28 + (b5 - b4) * 0.33
                    + (income - b5) * 0.35;
        }
        return tax;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in).useLocale(Locale.US);
        System.out.println("Historical 2009 textbook tax example");
        System.out.print("Enter filing status (0-3) and taxable income: ");
        int status = input.nextInt();
        double income = input.nextDouble();
        try {
            System.out.printf(Locale.US, "Tax: $%.2f%n", computeTax(status, income));
        } catch (IllegalArgumentException ex) {
            System.out.println("Invalid input: " + ex.getMessage());
        }
    }
}
