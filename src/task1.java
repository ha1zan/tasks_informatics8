import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static class Student {
        String name;
        String surname;
        double grade;

        Student(String name, String surname, double grade) {
            this.name = name;
            this.surname = surname;
            this.grade = grade;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        List<Student> students = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String name = scanner.next();
            String surname = scanner.next();
            double grade = scanner.nextDouble();
            students.add(new Student(name, surname, grade));
        }

        for (Student s : students) {
            if (s.grade > 75) {
                if (s.grade == (long) s.grade) {
                    System.out.println(s.name + " " + s.surname + " " + (long) s.grade);
                } else {
                    System.out.println(s.name + " " + s.surname + " " + s.grade);
                }
            }
        }
        scanner.close();
    }
}
