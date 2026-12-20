import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class task10 {
    static class Book {
        String title;
        String author;
        int year;

        Book(String title, String author, int year) {
            this.title = title;
            this.author = author;
            this.year = year;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());
        List<Book> books = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine().trim();
            String[] parts = line.split("\\s+");
            int year = Integer.parseInt(parts[parts.length - 1]);
            String author = parts[parts.length - 2];
            String title = String.join(" ", Arrays.copyOfRange(parts, 0, parts.length - 2));
            books.add(new Book(title, author, year));
        }

        for (Book b : books) {
            if (b.year > 2000) {
                System.out.println(b.title + " " + b.author + " " + b.year);
            }
        }
    }
}