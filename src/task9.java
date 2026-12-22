import java.util.ArrayList;
import java.util.Scanner;

public class task9 {

    static class Employee {
        private final String name;
        private final double salary;

        Employee(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }

        public String getName() {
            return name;
        }

        public double getSalary() {
            return salary;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        ArrayList<Employee> employees = new ArrayList<>();

        double sum = 0.0;
        for (int i = 0; i < n; i++) {
            String name = scanner.next();
            double salary = scanner.nextDouble();
            employees.add(new Employee(name, salary));
            sum += salary;
        }

        if (employees.isEmpty()) {
            scanner.close();
            return;
        }

        double average = sum / employees.size();

        for (Employee employee : employees) {
            if (employee.getSalary() > average) {
                System.out.println(employee.getName());
            }
        }

        scanner.close();
    }
}
