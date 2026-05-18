import java.util.Scanner;

public class WeeklyTemperatures {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String[] days = {
                "Monday",
                "Tuesday",
                "Wednesday",
                "Thursday",
                "Friday",
                "Saturday",
                "Sunday"
        };

        double[] temperatures = new double[7];

        double total = 0;

        for (int i = 0; i < days.length; i++) {

            System.out.print("Enter average temperature for " + days[i] + ": ");
            temperatures[i] = input.nextDouble();

            total += temperatures[i];
        }

        input.nextLine();

        System.out.print("\nEnter a day of the week or type 'week': ");
        String choice = input.nextLine();

        if (choice.equalsIgnoreCase("week")) {

            System.out.println("\nWeekly Temperatures:");

            for (int i = 0; i < days.length; i++) {
                System.out.println(days[i] + ": " + temperatures[i]);
            }

            double average = total / temperatures.length;

            System.out.println("\nWeekly Average Temperature: " + average);

        } else {

            boolean found = false;

            for (int i = 0; i < days.length; i++) {

                if (choice.equalsIgnoreCase(days[i])) {

                    System.out.println(days[i] + "'s temperature is: " + temperatures[i]);

                    found = true;
                }
            }

            if (!found) {
                System.out.println("Day not found.");
            }
        }

        input.close();
    }
}