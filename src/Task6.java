import java.util.Scanner;
import java.util.Locale;

public class Task6 {
    static class Circle {
        double radius;

        Circle(double radius) {
            this.radius = radius;
        }

        double area() {
            return Math.PI * radius * radius;
        }

        double circumference() {
            return 2 * Math.PI * radius;
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Circle c = new Circle(in.nextDouble());

        System.out.printf(Locale.US, "%.2f%n", c.area());
        System.out.printf(Locale.US, "%.2f%n", c.circumference());
    }
}
