import java.util.ArrayList;
import java.util.Scanner;

public class task3 {

    static class Rectangle {
        int width;
        int height;

        Rectangle(int width, int height) {
            this.width = width;
            this.height = height;
        }

        int area() {
            return width * height;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        ArrayList<Rectangle> rectangles = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int width = scanner.nextInt();
            int height = scanner.nextInt();
            rectangles.add(new Rectangle(width, height));
        }

        for (Rectangle rectangle : rectangles) {
            System.out.println(rectangle.area());
        }

        scanner.close();
    }
}
