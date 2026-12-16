// Slides 35, 36, 37, 38 in Chapter03_Selections_Enhanced.pptx
import java.util.Locale;
import java.util.Scanner;

/** COMP 110, Revel 3.8. Textbook classification exercise for adults 20+.
 * Inputs: positive finite pounds and inches. Demonstrates units and selection.
 */
public class ComputeAndInterpretBMI {
    public static double computeBMI(double pounds, double inches) {
        if (!Double.isFinite(pounds) || !Double.isFinite(inches)
                || pounds <= 0 || inches <= 0) {
            throw new IllegalArgumentException("Weight and height must be positive and finite");
        }
        final double KILOGRAMS_PER_POUND = 0.45359237;
        final double METERS_PER_INCH = 0.0254;
        double meters = inches * METERS_PER_INCH;
        double bmi = pounds * KILOGRAMS_PER_POUND / (meters * meters);
        if (!Double.isFinite(bmi) || bmi <= 0) {
            throw new IllegalArgumentException("Input magnitude is outside this example's range");
        }
        return bmi;
    }

    public static String interpretBMI(double bmi) {
        if (!Double.isFinite(bmi) || bmi <= 0) {
            throw new IllegalArgumentException("BMI must be positive and finite");
        }
        if (bmi < 18.5) return "Underweight";
        else if (bmi < 25.0) return "Normal";
        else if (bmi < 30.0) return "Overweight";
        else return "Obese";
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in).useLocale(Locale.US);
        System.out.print("Enter weight (pounds) and height (inches): ");
        double pounds = input.nextDouble();
        double inches = input.nextDouble();
        try {
            double bmi = computeBMI(pounds, inches);
            System.out.printf(Locale.US, "BMI: %.2f%nTextbook category: %s%n",
                    bmi, interpretBMI(bmi));
        } catch (IllegalArgumentException ex) {
            System.out.println("Invalid input: " + ex.getMessage());
        }
    }
}
