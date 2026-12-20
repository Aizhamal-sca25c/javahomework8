import java.util.Scanner;

public class Task4 {
    static class Temperature {
        String city;
        double value;

        Temperature(String city, double value) {
            this.city = city;
            this.value = value;
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        Temperature[] records = new Temperature[n];
        double max = Double.NEGATIVE_INFINITY;

        for (int i = 0; i < n; i++) {
            records[i] = new Temperature(in.next(), in.nextDouble());
            if (records[i].value > max) {
                max = records[i].value;
            }
        }

        for (Temperature t : records) {
            if (t.value == max) {
                System.out.println(t.city + " " + t.value);
            }
        }
    }
}