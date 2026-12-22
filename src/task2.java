import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class task2 {

    static class Point {
        double x;
        double y;

        Point(double x, double y) {
            this.x = x;
            this.y = y;
        }

        double distance(Point p) {
            double dx = this.x - p.x;
            double dy = this.y - p.y;
            return Math.hypot(dx, dy); // то же самое, что Math.sqrt(dx * dx + dy * dy)
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Point> points = new ArrayList<>();

        for (int i = 0; i < 2; i++) {
            double x = scanner.nextDouble();
            double y = scanner.nextDouble();
            points.add(new Point(x, y));
        }

        double dist = points.get(0).distance(points.get(1));
        System.out.printf(Locale.US, "%.2f%n", dist);

        scanner.close();
    }
}
