import java.util.ArrayList;
import java.util.Scanner;

public class task10 {

    static class Book {
        private final String title;
        private final String author;
        private final int year;

        Book(String title, String author, int year) {
            this.title = title;
            this.author = author;
            this.year = year;
        }

        int getYear() {
            return year;
        }

        @Override
        public String toString() {
            return title + " " + author + " " + year;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        scanner.nextLine(); // съедаем перевод строки после числа n

        ArrayList<Book> books = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                i--;
                continue;
            }

            String[] parts = line.split("\\s+");
            int year = Integer.parseInt(parts[parts.length - 1]);
            String author = parts[parts.length - 2];

            StringBuilder titleBuilder = new StringBuilder();
            for (int j = 0; j < parts.length - 2; j++) {
                if (j > 0) {
                    titleBuilder.append(" ");
                }
                titleBuilder.append(parts[j]);
            }

            books.add(new Book(titleBuilder.toString(), author, year));
        }

        for (Book book : books) {
            if (book.getYear() > 2000) {
                System.out.println(book);
            }
        }

        scanner.close();
    }
}
