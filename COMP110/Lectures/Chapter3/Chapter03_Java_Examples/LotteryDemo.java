import java.util.Scanner;

/**
 * COMP 110 - Chapter 3: Selections
 * Slides 60, 61, 62, 63
 * Minimum Java version for this source: 8
 * Assumptions: Random draw 00-99. Optional argument sets a fixed draw for testing.
 */
public class LotteryDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a guess from 00 to 99: ");
        int guess = input.nextInt();
        if (guess < 0 || guess > 99) {
            System.out.println("Invalid guess");
            return;
        }
        int draw = (int) (Math.random() * 100);
        if (args.length > 1) {
            System.out.println("Usage: java LotteryDemo [fixed-draw-0-99]");
            return;
        }
        if (args.length == 1) {
            try { draw = Integer.parseInt(args[0]); }
            catch (NumberFormatException ex) {
                System.out.println("Invalid draw");
                return;
            }
        }
        if (draw < 0 || draw > 99) {
            System.out.println("Invalid draw");
            return;
        }
        int d1 = draw / 10, d2 = draw % 10;
        int g1 = guess / 10, g2 = guess % 10;
        int prize;
        if (guess == draw) {
            prize = 10000;
        } else if (g1 == d2 && g2 == d1) {
            prize = 3000;
        } else if (g1 == d1 || g1 == d2 || g2 == d1 || g2 == d2) {
            prize = 1000;
        } else {
            prize = 0;
        }
        System.out.printf("Draw: %02d%nGuess: %02d%n", draw, guess);
        System.out.println("Textbook award: $" + prize);
    }
}
