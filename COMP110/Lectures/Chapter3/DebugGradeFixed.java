// Slides 84 in Chapter03_Selections_Enhanced.pptx
import java.util.Locale;
import java.util.Scanner;

/** COMP 110, Revel 3.16. Corrected partner for DebugGradeTrace.
 * Put a breakpoint at the if and inspect score for 79.9, 80, and 80.1.
 */
public class DebugGradeFixed {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in).useLocale(Locale.US);
        System.out.print("Enter a score from 0 to 100: ");
        double score = input.nextDouble();
        if (!Double.isFinite(score) || score < 0 || score > 100) {
            System.out.println("Invalid score");
            return;
        }
        if (score >= 80) {
            System.out.println("At least 80");
        } else {
            System.out.println("Below 80");
        }
    }
}
