/* COMP 182 Lecture 02: Rational. Java 17+. */
public final class Rational extends Number implements Comparable<Rational> {
    private static final long serialVersionUID = 1L;
    private final int numerator, denominator;
    public int getNumerator() { return numerator; }
    public int getDenominator() { return denominator; }
    Rational() { this(0, 1); }
    Rational(int n, int d) { this((long) n, (long) d); }
    private Rational(long n, long d) {
        if (d == 0) throw new IllegalArgumentException("zero denominator");
        if (d < 0) { n = -n; d = -d; }
        long divisor = gcd(Math.abs(n), d);
        numerator = Math.toIntExact(n / divisor);
        denominator = Math.toIntExact(d / divisor);
    }
    private static long gcd(long n, long d) {
        while (d != 0) { long remainder = n % d; n = d; d = remainder; }
        return n;
    }
    Rational add(Rational r) { return new Rational((long) numerator * r.denominator + (long) r.numerator * denominator, (long) denominator * r.denominator); }
    Rational subtract(Rational r) { return new Rational((long) numerator * r.denominator - (long) r.numerator * denominator, (long) denominator * r.denominator); }
    Rational multiply(Rational r) { return new Rational((long) numerator * r.numerator, (long) denominator * r.denominator); }
    Rational divide(Rational r) {
        if (r.numerator == 0) throw new ArithmeticException("division by zero");
        return new Rational((long) numerator * r.denominator, (long) denominator * r.numerator);
    }
    @Override public int compareTo(Rational r) { return Long.compare((long) numerator * r.denominator, (long) r.numerator * denominator); }
    @Override public boolean equals(Object o) {
        if (!(o instanceof Rational)) return false;
        Rational r = (Rational) o;
        return numerator == r.numerator && denominator == r.denominator;
    }
    @Override public int hashCode() { return 31 * numerator + denominator; }
    @Override public String toString() { return numerator + "/" + denominator; }
    @Override public int intValue() { return numerator / denominator; }
    @Override public long longValue() { return (long) numerator / denominator; }
    @Override public float floatValue() { return (float) numerator / denominator; }
    @Override public double doubleValue() { return (double) numerator / denominator; }
}
