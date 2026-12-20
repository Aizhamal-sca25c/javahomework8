import java.util.Scanner;

public class Task10 {
    static class Book {
        String title, author;
        int year;

        Book(String title, String author, int year) {
            this.title = title;
            this.author = author;
            this.year = year;
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = Integer.parseInt(in.nextLine());

        Book[] books = new Book[n];

        for (int i = 0; i < n; i++) {
            String line = in.nextLine().trim();
            String[] parts = line.split("\\s+");

            int year = Integer.parseInt(parts[parts.length - 1]);
            String author = parts[parts.length - 2];

            StringBuilder title = new StringBuilder();

            for (int j = 0; j < parts.length - 2; j++) {
                if (j > 0) title.append(" ");
                title.append(parts[j]);
            }

            books[i] = new Book(title.toString(), author, year);
        }

        for (Book b : books) {
            if (b.year > 2000) {
                System.out.println(b.title + " " + b.author + " " + b.year);
            }
        }
    }
}
