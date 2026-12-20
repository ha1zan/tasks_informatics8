import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class task9 {
    static class Employee {
        String name;
        double salary;

        Employee(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        int n = sc.nextInt();
        List<Employee> employees = new ArrayList<>();

        double sum = 0;
        for (int i = 0; i < n; i++) {
            String name = sc.next();
            double salary = sc.nextDouble();
            employees.add(new Employee(name, salary));
            sum += salary;
        }

        double avg = n > 0 ? sum / n : 0;
        for (Employee e : employees) {
            if (e.salary > avg) {
                System.out.println(e.name);
            }
        }
    }
}