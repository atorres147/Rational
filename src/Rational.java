import java.math.BigInteger;

public class Rational
        extends Number implements Comparable<Rational> {
    private final BigInteger numerator;
    private final BigInteger denominator;

    public Rational() {
        this(BigInteger.ZERO, BigInteger.ONE);
    }

    public Rational(BigInteger numerator, BigInteger denominator) {
        if (denominator.equals(BigInteger.ZERO)) {
            throw new IllegalArgumentException("Denominator cannot be zero.");
        }

        BigInteger gcd = numerator.gcd(denominator);
        BigInteger sign = denominator.signum() > 0 ? BigInteger.ONE : BigInteger.valueOf(-1);

        this.numerator = numerator.multiply(sign).divide(gcd);
        this.denominator = denominator.abs().divide(gcd);
    }

    public BigInteger getNumerator() {
        return numerator;
    }

    public BigInteger getDenominator() {
        return denominator;
    }

    public Rational add(Rational other) {
        BigInteger n = numerator.multiply(other.denominator).add(denominator.multiply(other.numerator));
        BigInteger d = denominator.multiply(other.denominator);
        return new Rational(n, d);
    }

    public Rational subtract(Rational other) {
        BigInteger n = numerator.multiply(other.denominator).subtract(denominator.multiply(other.numerator));
        BigInteger d = denominator.multiply(other.denominator);
        return new Rational(n, d);
    }

    public Rational multiply(Rational other) {
        return new Rational(numerator.multiply(other.numerator), denominator.multiply(other.denominator));
    }

    public Rational divide(Rational other) {
        return new Rational(numerator.multiply(other.denominator), denominator.multiply(other.numerator));
    }

    @Override
    public String toString() {
        if (denominator.equals(BigInteger.ONE)) {
            return numerator.toString();
        } else {
            return numerator + "/" + denominator;
        }
    }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Rational other) {
            return this.numerator.equals(other.numerator) && this.denominator.equals(other.denominator);
        }
        return false;
    }

    @Override
    public int compareTo(Rational other) {
        BigInteger left = numerator.multiply(other.denominator);
        BigInteger right = denominator.multiply(other.numerator);
        return left.compareTo(right);
    }

    @Override
    public int intValue() {
        return (int) doubleValue();
    }

    @Override
    public long longValue() {
        return (long) doubleValue();
    }

    @Override
    public float floatValue() {
        return (float) doubleValue();
    }

    @Override
    public double doubleValue() {
        return numerator.doubleValue() / denominator.doubleValue();
    }
}

