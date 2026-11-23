// Lecture slides: 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88
/**
 * An immutable fraction with reduced int fields and a positive denominator.
 * An invalid constructor argument produces 0/1 and prints a message.
 * Arithmetic returns null and prints a message for an invalid operation or
 * a reduced result outside the int range. Callers check the returned reference.
 * Comparison and arithmetic expect non-null Rational arguments.
 */
public final class Rational {
    private final int numerator;
    private final int denominator;

    public Rational() { this(0, 1); }

    public Rational(int numerator, int denominator) {
        long n = numerator;
        long d = denominator;
        if (d == 0) {
            System.out.println("Denominator cannot be zero. Using 0/1.");
            n = 0;
            d = 1;
        }
        if (d < 0) { n = -n; d = -d; }
        long divisor = gcd(Math.abs(n), d);
        n /= divisor;
        d /= divisor;
        if (n < Integer.MIN_VALUE || n > Integer.MAX_VALUE
                || d > Integer.MAX_VALUE) {
            System.out.println("Reduced fraction is out of range. Using 0/1.");
            n = 0;
            d = 1;
        }
        this.numerator = (int) n;
        this.denominator = (int) d;
    }

    private static long gcd(long a, long b) {
        while (b != 0) {
            long remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }

    // Long products and sums of the int fields fit in long.
    // Reduce before checking the int bounds, then cast safely.
    private static Rational checkedResult(long n, long d) {
        if (d == 0) {
            System.out.println("Cannot divide by zero.");
            return null;
        }
        if (d < 0) { n = -n; d = -d; }
        long divisor = gcd(Math.abs(n), d);
        n /= divisor;
        d /= divisor;
        if (n < Integer.MIN_VALUE || n > Integer.MAX_VALUE
                || d > Integer.MAX_VALUE) {
            System.out.println("Result is outside the int range.");
            return null;
        }
        return new Rational((int) n, (int) d);
    }

    public int getNumerator() { return numerator; }
    public int getDenominator() { return denominator; }

    @Override
    public String toString() { return numerator + "/" + denominator; }

    public Rational add(Rational other) {
        long n = (long) numerator * other.denominator
               + (long) other.numerator * denominator;
        long d = (long) denominator * other.denominator;
        return checkedResult(n, d);
    }

    public Rational subtract(Rational other) {
        long n = (long) numerator * other.denominator
               - (long) other.numerator * denominator;
        long d = (long) denominator * other.denominator;
        return checkedResult(n, d);
    }

    public Rational multiply(Rational other) {
        return checkedResult((long) numerator * other.numerator,
                (long) denominator * other.denominator);
    }

    public Rational divide(Rational other) {
        if (other.numerator == 0) {
            System.out.println("Cannot divide by a zero Rational.");
            return null;
        }
        return checkedResult((long) numerator * other.denominator,
                (long) denominator * other.numerator);
    }

    public int compareTo(Rational other) {
        long left = (long) numerator * other.denominator;
        long right = (long) other.numerator * denominator;
        if (left < right) return -1;
        if (left > right) return 1;
        return 0;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Rational)) return false;
        Rational other = (Rational) object;
        return numerator == other.numerator && denominator == other.denominator;
    }

    @Override
    public int hashCode() { return 31 * numerator + denominator; }
}
