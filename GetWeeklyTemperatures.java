import java.util.ArrayList;
import java.util.Scanner;

public class WeeklyTemperatureTracker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        ArrayList<String> days = new ArrayList<>();
        ArrayList<Double> temps = new ArrayList<>();

        
        days.add("Monday");
        days.add("Tuesday");
        days.add("Wednesday");
        days.add("Thursday");
        days.add("Friday");
        days.add("Saturday");
        days.add("Sunday");

        
        for (String day : days) {
            System.out.print("Enter the average temperature for " + day + ": ");
            double temp = input.nextDouble();
            temps.add(temp);
        }

        input.nextLine();

        
        while (true) {
            System.out.print("\nEnter a day of the week (Monday–Sunday) or 'week' to see all: ");
            String choice = input.nextLine().trim();

            if (choice.equalsIgnoreCase("week")) {
                double total = 0;
                System.out.println("\nWeekly Temperatures:");
                for (int i = 0; i < days.size(); i++) {
                    System.out.println(days.get(i) + ": " + temps.get(i) + "°");
                    total += temps.get(i);
                }
                double average = total / days.size();
                System.out.printf("Weekly Average Temperature: %.2f°\n", average);
                break;

            } else if (days.contains(capitalize(choice))) {
                int index = days.indexOf(capitalize(choice));
                System.out.println(days.get(index) + ": " + temps.get(index) + "°");
            } else {
                System.out.println("Invalid entry. Please enter a valid day or 'week'.");
            }
        }

        input.close();
    }

    
    private static String capitalize(String str) {
        if (str == null || str.isEmpty()) return str;
        return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
    }
}