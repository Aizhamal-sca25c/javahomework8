import java.util.Scanner;

public class Task9 {
    static class Employee {
        String name;
        double salary;

        Employee(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();

        Employee[] employees = new Employee[n];
        double total = 0;

        for (int i = 0; i < n; i++) {
            employees[i] = new Employee(in.next(), in.nextDouble());
            total += employees[i].salary;
        }

        double average = total / n;

        for (Employee e : employees) {
            if (e.salary > average) {
                System.out.println(e.name + " " + e.salary);
            }
        }
    }
}
