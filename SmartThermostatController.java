import java.util.Scanner;

public class SmartThermostatController {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        char season = Character.toUpperCase(scanner.next().charAt(0));
        double roomTemperature = scanner.nextDouble();

        String seasonName;
        String activeMode;
        Integer targetTemperature = null;

        if (season == 'S') {
            seasonName = "Summer";

            if (roomTemperature > 28) {
                activeMode = "High Cool";
                targetTemperature = 24;
            } else if (roomTemperature >= 23) {
                activeMode = "Eco Cool";
                targetTemperature = 25;
            } else {
                activeMode = "Fan Only";
            }

        } else if (season == 'W') {
            seasonName = "Winter";

            if (roomTemperature < 16) {
                activeMode = "High Heat";
                targetTemperature = 22;
            } else if (roomTemperature <= 22) {
                activeMode = "Eco Heat";
                targetTemperature = 20;
            } else {
                activeMode = "Fan Only";
            }

        } else {
            System.out.println("Invalid season. Enter S or W.");
            scanner.close();
            return;
        }

        System.out.printf("Season: %s | Temp: %.0f C -> Mode: %s%n",
                seasonName, roomTemperature, activeMode);

        if (targetTemperature != null) {
            System.out.println("Recommended Target: "
                    + targetTemperature + " C");
        }

        scanner.close();
    }
}