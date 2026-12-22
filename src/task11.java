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
            if (!isValidDate(day, month, year)) {
                throw new IllegalArgumentException(
                        String.format("Invalid date: %02d.%02d.%04d", day, month, year)
                );
            }
            this.day = day;
            this.month = month;
            this.year = year;
        }

        public static boolean isLeapYear(int year) {
            return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        }

        public static boolean isValidDate(int day, int month, int year) {
            if (year < 1 || year > 9999 || month < 1 || month > 12) {
                return false;
            }
            int[] daysInMonth = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
            int maxDay = daysInMonth[month - 1];
            if (month == 2 && isLeapYear(year)) {
                maxDay = 29;
            }
            return day >= 1 && day <= maxDay;
        }

        public boolean isValidDate() {
            return isValidDate(this.day, this.month, this.year);
        }

        public boolean updateDate(int d, int m, int y) {
            if (!isValidDate(d, m, y)) {
                System.out.printf("Error: Cannot update to invalid date (%d/%d/%d).%n", d, m, y);
                return false;
            }
            this.day = d;
            this.month = m;
            this.year = y;
            return true;
        }

        public String getDayOfWeek() {
            LocalDate date = LocalDate.of(year, month, day);
            String name = date.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
            return name.substring(0, 1).toUpperCase(Locale.ENGLISH) + name.substring(1).toLowerCase(Locale.ENGLISH);
        }

        public long calculateDifference(Date otherDate) {
            if (otherDate == null) {
                throw new IllegalArgumentException("Other date cannot be null");
            }
            LocalDate first = LocalDate.of(this.year, this.month, this.day);
            LocalDate second = LocalDate.of(otherDate.year, otherDate.month, otherDate.day);
            return Math.abs(ChronoUnit.DAYS.between(first, second));
        }

        public String formatReadable() {
            LocalDate date = LocalDate.of(year, month, day);
            String monthName = date.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
            String formattedMonth = monthName.substring(0, 1).toUpperCase(Locale.ENGLISH)
                    + monthName.substring(1).toLowerCase(Locale.ENGLISH);
            return formattedMonth + " " + day + ", " + year;
        }

        public void printDate() {
            System.out.println(formatReadable());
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
            return formatReadable();
        }
    }

    public static void main(String[] args) {
        ArrayList<Date> dates = new ArrayList<>();

        // 1. Создание валидных дат и проверка невалидных
        Date d1 = new Date(1, 1, 2023);
        Date d2 = new Date(29, 2, 2024); // високосный год
        Date d3 = new Date(15, 6, 2022);
        Date d4 = new Date(10, 1, 2023);

        dates.add(d1);
        dates.add(d2);
        dates.add(d3);
        dates.add(d4);

        try {
            Date invalid = new Date(29, 2, 2023); // не високосный год
            dates.add(invalid);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid Date creation: " + e.getMessage());
        }

        // 2. Обновление даты (валидное и невалидное)
        System.out.print("Before update: ");
        d4.printDate();
        d4.updateDate(31, 2, 2023); // ошибка
        d4.updateDate(5, 1, 2023);  // ок
        System.out.print("After update: ");
        d4.printDate();

        // 3. День недели
        System.out.println(d1 + " -> " + d1.getDayOfWeek());
        System.out.println(d2 + " -> " + d2.getDayOfWeek());

        // 4. Разница в днях (с учётом високосных лет)
        long diff = d1.calculateDifference(d2);
        System.out.println("Difference between " + d1 + " and " + d2 + ": " + diff + " days");

        // 5. Сортировка ArrayList<Date> через Collections.sort()
        Collections.sort(dates);
        System.out.println("Sorted dates:");
        for (Date date : dates) {
            System.out.println(" - " + date + " (" + date.getDayOfWeek() + ")");
        }
