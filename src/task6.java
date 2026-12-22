import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

public class task6 {

    static class Circle {
        private final double radius;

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
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        ArrayList<Circle> circles = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            double radius = scanner.nextDouble();
            circles.add(new Circle(radius));
        }

        for (Circle circle : circles) {
            System.out.printf(Locale.US, "%.2f %.2f%n", circle.area(), circle.circumference());
        }

        scanner.close();
    }
}
