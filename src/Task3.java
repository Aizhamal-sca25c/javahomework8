import java.util.Scanner;

public class Task3 {
    static class Rectangle {
        double width, height;

        Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }

        double area() {
            return width * height;
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        for (int i = 0; i < n; i++) {
            Rectangle r = new Rectangle(in.nextDouble(), in.nextDouble());
            System.out.printf("%.2f%n", r.area());
        }
    }
}
