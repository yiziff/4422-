// 文件名: Fraction.java
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Fraction {
    private long integer; // 整数部分
    private long numerator; // 分子
    private long denominator; // 分母

    public Fraction(long num, long den) {
        if (den == 0) throw new IllegalArgumentException("Denominator cannot be zero");
        long gcd = gcd(Math.abs(num), Math.abs(den));
        numerator = num / gcd;
        denominator = den / gcd;
        normalize();
    }

    public Fraction(long whole) {
        this(whole, 1);
    }

    private void normalize() {
        if (denominator < 0) {
            numerator = -numerator;
            denominator = -denominator;
        }
        if (numerator < 0) {
            integer = numerator / denominator - 1;
            numerator = numerator % denominator + denominator;
        } else {
            integer = numerator / denominator;
            numerator %= denominator;
        }
    }

    public Fraction add(Fraction other) {
        long num1 = integer * denominator + numerator;
        long num2 = other.integer * other.denominator + other.numerator;
        long newNum = num1 * other.denominator + num2 * denominator;
        long newDen = denominator * other.denominator;
        return new Fraction(newNum, newDen);
    }

    public Fraction subtract(Fraction other) {
        long num1 = integer * denominator + numerator;
        long num2 = other.integer * other.denominator + other.numerator;
        long newNum = num1 * other.denominator - num2 * denominator;
        long newDen = denominator * other.denominator;
        return new Fraction(newNum, newDen);
    }

    public Fraction multiply(Fraction other) {
        long num1 = integer * denominator + numerator;
        long num2 = other.integer * other.denominator + other.numerator;
        long newNum = num1 * num2;
        long newDen = denominator * other.denominator;
        return new Fraction(newNum, newDen);
    }

    public Fraction divide(Fraction other) {
        long num1 = integer * denominator + numerator;
        long num2 = other.integer * other.denominator + other.numerator;
        if (num2 == 0) throw new ArithmeticException("Division by zero");
        long newNum = num1 * other.denominator;
        long newDen = denominator * num2;
        return new Fraction(newNum, newDen);
    }

    public boolean greaterOrEqual(Fraction other) {
        Fraction diff = this.subtract(other);
        return diff.integer > 0 || (diff.integer == 0 && diff.numerator >= 0);
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Fraction)) return false;
        Fraction other = (Fraction) obj;
        return this.subtract(other).numerator == 0 && this.subtract(other).integer == 0;
    }

    @Override
    public String toString() {
        if (denominator == 1) return String.valueOf(integer + numerator);
        if (integer == 0) {
            if (numerator == 0) return "0";
            return numerator + "/" + denominator;
        }
        if (numerator == 0) return String.valueOf(integer);
        return integer + "'" + numerator + "/" + denominator;
    }

    public static Fraction parse(String s) {
        s = s.trim();
        if (s.contains("'")) {
            String[] parts = s.split("'");
            long whole = Long.parseLong(parts[0]);
            String[] frac = parts[1].split("/");
            long num = Long.parseLong(frac[0]);
            long den = Long.parseLong(frac[1]);
            return new Fraction(whole * den + num, den);
        } else if (s.contains("/")) {
            String[] frac = s.split("/");
            return new Fraction(Long.parseLong(frac[0]), Long.parseLong(frac[1]));
        } else {
            return new Fraction(Long.parseLong(s));
        }
    }

    // 新增方法：检查是否为真分数（有分数部分）
    public boolean isProperFraction() {
        return numerator != 0; // 真分数需有分数部分
    }

    private static long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}