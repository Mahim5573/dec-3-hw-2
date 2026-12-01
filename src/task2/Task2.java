
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {

        // Create a List to store temperature values
        List<Double> temperatures = new ArrayList<>();

        // Read temperature values from file
        try {
            File file = new File("temperatures.txt");
            Scanner scanner = new Scanner(file);

            while (scanner.hasNextDouble()) {
                double temperature = scanner.nextDouble();
                temperatures.add(temperature);
            }

            scanner.close();

            // Check if the list is empty
            if (temperatures.isEmpty()) {
                System.out.println("No temperature data found.");
                return;
            }

            // Find maximum and minimum temperatures
            double max = temperatures.get(0);
            double min = temperatures.get(0);

            double sum = 0;

            for (double temp : temperatures) {

                if (temp > max) {
                    max = temp;
                }

                if (temp < min) {
                    min = temp;
                }

                sum += temp;
            }

            // Calculate average
            double average = sum / temperatures.size();

            // Display results
            System.out.println("Temperature readings: " + temperatures);
            System.out.println("Maximum temperature: " + max);
            System.out.println("Minimum temperature: " + min);
            System.out.println("Average temperature: " + average);

        } catch (FileNotFoundException e) {
            System.out.println("Temperature file not found!");
        }
    }
}
