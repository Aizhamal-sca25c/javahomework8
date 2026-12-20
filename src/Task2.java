import java.util.Scanner;

public class Task2 {
    static class Point {
        double x, y;

        Point(double x, double y) {
            this.x = x;
            this.y = y;
        }

        double distance(Point p) {
            return Math.sqrt(Math.pow(x - p.x, 2) + Math.pow(y - p.y, 2));
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        Point p1 = new Point(in.nextDouble(), in.nextDouble());
        Point p2 = new Point(in.nextDouble(), in.nextDouble());

        System.out.printf("%.2f%n", p1.distance(p2));
    }
}
