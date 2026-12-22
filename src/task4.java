import java.util.ArrayList;
import java.util.Scanner;

public class task4 {

    static class Temperature {
        private final String city;
        private final int value;

        Temperature(String city, int value) {
            this.city = city;
            this.value = value;
        }

        public int getTemperature() {
            return value;
        }

        @Override
        public String toString() {
            return city + " " + value;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        ArrayList<Temperature> records = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String city = scanner.next();
            int value = scanner.nextInt();
            records.add(new Temperature(city, value));
        }

        if (records.isEmpty()) {
            scanner.close();
            return;
        }

        int maxTemp = records.get(0).getTemperature();
        for (Temperature record : records) {
            if (record.getTemperature() > maxTemp) {
                maxTemp = record.getTemperature();
            }
        }

        for (Temperature record : records) {
            if (record.getTemperature() == maxTemp) {
                System.out.println(record);
            }
        }

        scanner.close();
    }
}
