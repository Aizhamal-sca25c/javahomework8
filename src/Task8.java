import java.util.Scanner;

public class Task8 {
    static class Fraction {
        int numerator, denominator;

        Fraction(int numerator, int denominator) {
            this.numerator = numerator;
            this.denominator = denominator;
        }

        int gcd(int a, int b) {
            a = Math.abs(a);
            b = Math.abs(b);

            while (b != 0) {
                int temp = b;
                b = a % b;
                a = temp;
            }

            return a;
        }

        Fraction add(Fraction f) {
            int num = numerator * f.denominator + f.numerator * denominator;
            int den = denominator * f.denominator;

            int divisor = gcd(num, den);
            num /= divisor;
            den /= divisor;

            if (den < 0) {
                num = -num;
                den = -den;
            }

            return new Fraction(num, den);
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int n1 = in.nextInt();
        int d1 = in.nextInt();
        int n2 = in.nextInt();
        int d2 = in.nextInt();

        if (d1 == 0 || d2 == 0) {
            System.out.println("Invalid fraction");
            return;
        }

        Fraction f1 = new Fraction(n1, d1);
        Fraction f2 = new Fraction(n2, d2);

        Fraction result = f1.add(f2);

        System.out.println(result.numerator + "/" + result.denominator);
    }
}