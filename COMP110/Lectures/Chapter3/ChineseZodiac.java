// Slides 73 in Chapter03_Selections_Enhanced.pptx
import java.util.Scanner;

/** COMP 110, Revel 3.13. Textbook year % 12 mapping.
 * Does not model lunar-calendar date boundaries. Input: positive integer year.
 */
public class ChineseZodiac {
    public static String zodiac(int year) {
        if (year <= 0) throw new IllegalArgumentException("Year must be positive");
        return switch (year % 12) {
            case 0 -> "Monkey";
            case 1 -> "Rooster";
            case 2 -> "Dog";
            case 3 -> "Pig";
            case 4 -> "Rat";
            case 5 -> "Ox";
            case 6 -> "Tiger";
            case 7 -> "Rabbit";
            case 8 -> "Dragon";
            case 9 -> "Snake";
            case 10 -> "Horse";
            case 11 -> "Sheep";
            default -> throw new AssertionError("Unexpected remainder");
        };
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive year: ");
        int year = input.nextInt();
        if (year <= 0) {
            System.out.println("Invalid year");
            return;
        }
        System.out.println("Textbook zodiac: " + zodiac(year));
    }
}
