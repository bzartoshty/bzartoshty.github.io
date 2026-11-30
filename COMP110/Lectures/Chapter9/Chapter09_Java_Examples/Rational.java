// Lecture slides: 76, 77, 78, 79, 80, 81, 82, 83, 84, 85
/**
 * An immutable fraction reduced to lowest terms.
 * Use small classroom values. All fields and calculations use int.
 * A zero denominator or division by zero prints a message and produces 0/1.
 * Other object arguments are initialized Rational objects.
 */
public final class Rational {
    private final int numerator;
    private final int denominator;

    public Rational() { this(0, 1); }

    public Rational(int numerator, int denominator) {
        if (denominator == 0) {
            System.out.println("Denominator cannot be zero. Using 0/1.");
            numerator = 0;
            denominator = 1;
        }
        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }
        int divisor = gcd(Math.abs(numerator), denominator);
        this.numerator = numerator / divisor;
        this.denominator = denominator / divisor;
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }

    public int getNumerator() { return numerator; }
    public int getDenominator() { return denominator; }

    @Override
    public String toString() { return numerator + "/" + denominator; }

    public Rational add(Rational other) {
        int n = numerator * other.denominator
                + other.numerator * denominator;
        int d = denominator * other.denominator;
        return new Rational(n, d);
    }

    public Rational subtract(Rational other) {
        int n = numerator * other.denominator
                - other.numerator * denominator;
        int d = denominator * other.denominator;
        return new Rational(n, d);
    }

    public Rational multiply(Rational other) {
        return new Rational(numerator * other.numerator,
                denominator * other.denominator);
    }

    public Rational divide(Rational other) {
        if (other.numerator == 0) {
            System.out.println("Cannot divide by zero. Using 0/1.");
            return new Rational();
        }
        return new Rational(numerator * other.denominator,
                denominator * other.numerator);
    }

    public int compareTo(Rational other) {
        int left = numerator * other.denominator;
        int right = other.numerator * denominator;
        if (left < right) return -1;
        if (left > right) return 1;
        return 0;
    }

    // Overload for this introductory case study; no Object cast is needed.
    public boolean equals(Rational other) {
        return numerator == other.numerator && denominator == other.denominator;
    }
}
