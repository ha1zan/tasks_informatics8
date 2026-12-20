import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class task3 {
    static class Rectangle {
        int width, height;

        Rectangle(int width, int height) {
            this.width = width;
            this.height = height;
        }

        int area() {
            return width * height;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Rectangle> rects = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            rects.add(new Rectangle(sc.nextInt(), sc.nextInt()));
        }

        for (Rectangle r : rects) {
            System.out.println(r.area());
        }
    }
}
