import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

class Date implements Comparable<Date> {
    int day, month, year;

    Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    boolean isValidDate() {
        try {
            LocalDate.of(year, month, day);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    boolean updateDate(int day, int month, int year) {
        Date newDate = new Date(day, month, year);

        if (newDate.isValidDate()) {
            this.day = day;
            this.month = month;
            this.year = year;
            return true;
        }

        return false;
    }

    String getDayOfWeek() {
        if (!isValidDate()) {
            return "Invalid date";
        }

        return LocalDate.of(year, month, day)
                .getDayOfWeek()
                .getDisplayName(TextStyle.FULL, Locale.ENGLISH);
    }

    long calculateDifference(Date otherDate) {
        if (!isValidDate() || !otherDate.isValidDate()) {
            throw new IllegalArgumentException("Invalid date");
        }

        LocalDate first = LocalDate.of(year, month, day);
        LocalDate second = LocalDate.of(
                otherDate.year, otherDate.month, otherDate.day
        );

        return Math.abs(java.time.temporal.ChronoUnit.DAYS.between(first, second));
    }

    void printDate() {
        if (!isValidDate()) {
            System.out.println("Invalid date");
            return;
        }

        LocalDate date = LocalDate.of(year, month, day);
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("MMMM d, yyyy", Locale.ENGLISH);

        System.out.println(date.format(formatter));
    }

    @Override
    public int compareTo(Date other) {
        if (year != other.year) return Integer.compare(year, other.year);
        if (month != other.month) return Integer.compare(month, other.month);
        return Integer.compare(day, other.day);
    }
}

public class Main {
    public static void main(String[] args) {
        Date date1 = new Date(1, 1, 2023);
        Date date2 = new Date(15, 6, 2024);
        Date invalidDate = new Date(31, 2, 2023);

        System.out.println("Date 1:");
        date1.printDate();
        System.out.println("Valid: " + date1.isValidDate());

        System.out.println("Invalid date:");
        invalidDate.printDate();
        System.out.println("Valid: " + invalidDate.isValidDate());

        System.out.println("Updating date:");
        date1.updateDate(10, 5, 2023);
        date1.printDate();

        System.out.println("Day of week: " + date1.getDayOfWeek());

        System.out.println("Difference: " +
                date1.calculateDifference(date2) + " days");

        ArrayList<Date> dates = new ArrayList<>();
        dates.add(date2);
        dates.add(date1);
        dates.add(new Date(5, 3, 2022));

        Collections.sort(dates);

        System.out.println("Sorted dates:");
        for (Date d : dates) {
            d.printDate();
        }
    }
}