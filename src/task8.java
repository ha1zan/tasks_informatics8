import java.util.ArrayList;
import java.util.Scanner;

public class task8 {

    static class Fraction {
        private final int numerator;
        private final int denominator;

        Fraction(int numerator, int denominator) {
            if (denominator == 0) {
                throw new IllegalArgumentException("Denominator cannot be zero");
            }
            if (denominator < 0) {
                numerator = -numerator;
                denominator = -denominator;
            }
            int g = gcd(Math.abs(numerator), Math.abs(denominator));
            this.numerator = numerator / g;
            this.denominator = denominator / g;
        }

        private static int gcd(int a, int b) {
            while (b != 0) {
                int temp = a % b;
                a = b;
                b = temp;
            }
            return a == 0 ? 1 : a;
        }

        Fraction add(Fraction other) {
            int newNum = this.numerator * other.denominator + other.numerator * this.denominator;
            int newDen = this.denominator * other.denominator;
            return new Fraction(newNum, newDen);
        }

        @Override
        public String toString() {
            return numerator + "/" + denominator;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Fraction> fractions = new ArrayList<>();

        for (int i = 0; i < 2; i++) {
            int num = scanner.nextInt();
            int den = scanner.nextInt();
            fractions.add(new Fraction(num, den));
        }

        Fraction sum = fractions.get(0).add(fractions.get(1));
        System.out.println(sum);

        scanner.close();
    }
}
