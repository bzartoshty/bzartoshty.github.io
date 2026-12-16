import java.util.Scanner;

/**
 * COMP 110 - Chapter 3: Selections
 * Slides 66, 67
 * Minimum Java version for this source: 8
 * Assumptions: Intentional colon-label fall-through demonstration.
 */
public class SwitchFallThrough {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter day: ");
        int day = input.nextInt();
        switch (day) {
            case 1: System.out.println("One");
            case 2: System.out.println("Two");
            case 3: System.out.println("Three"); break;
            default: System.out.println("Other");
        }
    }
}
