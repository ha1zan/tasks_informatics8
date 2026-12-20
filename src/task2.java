import java.util.Locale;
import java.util.Scanner;

public class task2 {
    static class Point {
        double x, y;

        Point(double x, double y) {
            this.x = x;
            this.y = y;
        }

        double distance(Point p) {
            return Math.hypot(this.x - p.x, this.y - p.y);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        Point p1 = new Point(sc.nextDouble(), sc.nextDouble());
        Point p2 = new Point(sc.nextDouble(), sc.nextDouble());

        System.out.printf(Locale.US, "%.2f%n", p1.distance(p2));
    }
}