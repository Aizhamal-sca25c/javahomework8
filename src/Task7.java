import java.util.Scanner;
import java.util.Locale;

public class Task7 {
    static class Student {
        String name;
        int mathScore, physicsScore, chemistryScore;

        Student(String name, int math, int physics, int chemistry) {
            this.name = name;
            this.mathScore = math;
            this.physicsScore = physics;
            this.chemistryScore = chemistry;
        }

        double average() {
            return (mathScore + physicsScore + chemistryScore) / 3.0;
        }

        boolean hasPassed() {
            return mathScore >= 50 &&
                    physicsScore >= 50 &&
                    chemistryScore >= 50;
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        for (int i = 0; i < n; i++) {
            Student s = new Student(
                    in.next(), in.nextInt(), in.nextInt(), in.nextInt()
            );

            if (s.hasPassed()) {
                System.out.printf(Locale.US, "%s %.1f%n", s.name, s.average());
            }
        }
    }
}
