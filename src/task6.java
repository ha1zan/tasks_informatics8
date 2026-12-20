import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class task6 {
    static class Circle {
        double radius;

        Circle(double radius) {
            this.radius = radius;
        }

        double area() {
            return Math.PI * radius * radius;
        }

        double circumference() {
            return 2 * Math.PI * radius;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        int n = sc.nextInt();
        List<Circle> circles = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            circles.add(new Circle(sc.nextDouble()));
        }

        for (Circle c : circles) {
            System.out.printf(Locale.US, "%.2f %.2f%n", c.area(), c.circumference());
        }
    }
}