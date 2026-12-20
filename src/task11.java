import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

public class task11 {
    static class Date implements Comparable<Date> {
        private int day;
        private int month;
        private int year;

        public Date(int day, int month, int year) {
            this.day = day;
            this.month = month;
            this.year = year;
        }

        public static boolean isLeapYear(int year) {
            return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        }

        public boolean isValidDate() {
            if (year < 1 || month < 1 || month > 12 || day < 1) {
                return false;
            }
            int[] daysInMonth = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
            int maxDay = daysInMonth[month - 1];
            if (month == 2 && isLeapYear(year)) {
                maxDay = 29;
            }
            return day <= maxDay;
        }

        public boolean updateDate(int d, int m, int y) {
            Date candidate = new Date(d, m, y);
            if (!candidate.isValidDate()) {
                return false;
            }
            this.day = d;
            this.month = m;
            this.year = y;
            return true;
        }

        public String getDayOfWeek() {
            if (!isValidDate()) {
                throw new IllegalStateException("Invalid date");
            }
            DayOfWeek dow = LocalDate.of(year, month, day).getDayOfWeek();
            return dow.getDisplayName(TextStyle.FULL, Locale.ENGLISH);
        }

        public long calculateDifference(Date otherDate) {
            if (!this.isValidDate() || !otherDate.isValidDate()) {
                throw new IllegalArgumentException("Both dates must be valid");
            }
            LocalDate d1 = LocalDate.of(this.year, this.month, this.day);
            LocalDate d2 = LocalDate.of(otherDate.year, otherDate.month, otherDate.day);
            return Math.abs(ChronoUnit.DAYS.between(d1, d2));
        }

        public void printDate() {
            if (!isValidDate()) {
                System.out.println("Invalid Date (" + day + "/" + month + "/" + year + ")");
                return;
            }
            String monthName = LocalDate.of(year, month, day)
                    .getMonth()
                    .getDisplayName(TextStyle.FULL, Locale.ENGLISH);
            System.out.println(monthName + " " + day + ", " + year);
        }

        @Override
        public int compareTo(Date other) {
            if (this.year != other.year) {
                return Integer.compare(this.year, other.year);
            }
            if (this.month != other.month) {
                return Integer.compare(this.month, other.month);
            }
            return Integer.compare(this.day, other.day);
        }

        @Override
        public String toString() {
            return String.format("%04d-%02d-%02d", year, month, day);
        }
    }

    public static void main(String[] args) {
        Date d1 = new Date(1, 1, 2023);
        Date d2 = new Date(29, 2, 2024);
        Date invalid = new Date(29, 2, 2023);

        System.out.println("d1 valid: " + d1.isValidDate());
        System.out.println("d2 valid: " + d2.isValidDate());
        System.out.println("invalid valid: " + invalid.isValidDate());

        if (!invalid.updateDate(31, 4, 2023)) {
            System.out.println("Error: Failed to update to invalid date April 31, 2023.");
        }
        if (invalid.updateDate(15, 5, 2023)) {
            System.out.print("Updated date: ");
            invalid.printDate();
        }

        System.out.println("Day of week for d1: " + d1.getDayOfWeek());
        System.out.println("Day of week for d2: " + d2.getDayOfWeek());

        try {
            System.out.println("Difference between d1 and d2: " + d1.calculateDifference(d2) + " days");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        ArrayList<Date> dates = new ArrayList<>();
        dates.add(new Date(10, 3, 2025));
        dates.add(new Date(1, 1, 2023));
        dates.add(new Date(29, 2, 2024));
        dates.add(new Date(5, 3, 2025));
        dates.add(new Date(20, 12, 2022));

        Collections.sort(dates);

        System.out.println("Sorted dates:");
        for (Date d : dates) {
            d.printDate();
        }
    }
}
