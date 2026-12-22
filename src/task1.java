import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static class Student {
        String name;
        String surname;
        int grade;

        Student(String name, String surname, int grade) {
            this.name = name;
            this.surname = surname;
            this.grade = grade;
        }

        @Override
        public String toString() {
            return name + " " + surname + " " + grade;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        ArrayList<Student> students = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String name = scanner.next();
            String surname = scanner.next();
            int grade = scanner.nextInt();
            students.add(new Student(name, surname, grade));
        }

        for (Student student : students) {
            if (student.grade > 75) {
                System.out.println(student);
            }
        }

        scanner.close();
    }
}
