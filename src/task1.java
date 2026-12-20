import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class task1 {
    static class Student {
        String name;
        String surname;
        int grade;

        Student(String name, String surname, int grade) {
            this.name = name;
            this.surname = surname;
            this.grade = grade;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Student> students = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String name = sc.next();
            String surname = sc.next();
            int grade = sc.nextInt();
            students.add(new Student(name, surname, grade));
        }

        for (Student s : students) {
            if (s.grade > 75) {
                System.out.println(s.name + " " + s.surname + " " + s.grade);
            }
        }
    }
}