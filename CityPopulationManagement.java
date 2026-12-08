
import java.util.TreeMap;
import java.util.Scanner;
import java.util.Map;

public class CityPopulationManagement {

    public static void main(String[] args) {

        TreeMap<String, Long> cities = new TreeMap<>();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== City Population Management =====");
            System.out.println("1. Add City");
            System.out.println("2. Update Population");
            System.out.println("3. Display Cities Alphabetically");
            System.out.println("4. Find City with Highest Population");
            System.out.println("5. Display Cities Above 10 Lakh");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    System.out.print("Enter City Name: ");
                    String city = sc.nextLine();

                    if (cities.containsKey(city)) {
                        System.out.println("City Already Exists.");
                    } else {
                        System.out.print("Enter Population: ");
                        long population = sc.nextLong();

                        cities.put(city, population);

                        System.out.println("City Added Successfully.");
                    }
                    break;

                case 2:
                    System.out.print("Enter City Name: ");
                    String updateCity = sc.nextLine();

                    if (cities.containsKey(updateCity)) {

                        System.out.print("Enter New Population: ");
                        long newPopulation = sc.nextLong();

                        cities.put(updateCity, newPopulation);

                        System.out.println("Population Updated Successfully.");

                    } else {
                        System.out.println("City Not Found.");
                    }
                    break;

                case 3:
                    if (cities.isEmpty()) {
                        System.out.println("No City Records Available.");
                    } else {
                        System.out.println("\nCities in Alphabetical Order:");

                        for (Map.Entry<String, Long> entry : cities.entrySet()) {
                            System.out.println(
                                "City: " + entry.getKey() +
                                " | Population: " + entry.getValue()
                            );
                        }
                    }
                    break;

                case 4:
                    if (cities.isEmpty()) {
                        System.out.println("No City Records Available.");
                    } else {

                        String highestCity = "";
                        long highestPopulation = 0;

                        for (Map.Entry<String, Long> entry : cities.entrySet()) {

                            if (entry.getValue() > highestPopulation) {
                                highestPopulation = entry.getValue();
                                highestCity = entry.getKey();
                            }
                        }

                        System.out.println("\nCity with Highest Population:");
                        System.out.println("City: " + highestCity);
                        System.out.println("Population: " + highestPopulation);
                    }
                    break;

                case 5:
                    boolean found = false;

                    System.out.println("\nCities with Population Above 10 Lakh:");

                    for (Map.Entry<String, Long> entry : cities.entrySet()) {

                        if (entry.getValue() > 1000000) {

                            System.out.println(
                                "City: " + entry.getKey() +
                                " | Population: " + entry.getValue()
                            );

                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No Cities Found.");
                    }
                    break;

                case 6:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}
