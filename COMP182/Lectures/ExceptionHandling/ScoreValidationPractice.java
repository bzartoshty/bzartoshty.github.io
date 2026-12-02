/**
 * COMP 182 - Solution to the lecture's final practice problem.
 *
 * Compile: javac ScoreValidationPractice.java
 * Run:     java ScoreValidationPractice
 *
 * Try changing 105 to 0, 75, 100, or -1.
 */
public class ScoreValidationPractice {
    public static void main(String[] args) {
        try {
            checkScore(105);
            System.out.println("Score accepted.");
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public static void checkScore(int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException(
                    "Score must be 0 through 100.");
        }
    }
}

