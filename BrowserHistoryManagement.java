
import java.util.LinkedList;
import java.util.Scanner;

public class BrowserHistoryManagement {

    public static void main(String[] args) {

        LinkedList<String> history = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Browser History Menu =====");
            System.out.println("1. Add Visited Website URL");
            System.out.println("2. Display Browsing History");
            System.out.println("3. Remove Particular URL");
            System.out.println("4. Display Most Recently Visited Website");
            System.out.println("5. Clear Complete Browsing History");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    System.out.print("Enter Website URL: ");
                    String url = sc.nextLine();

                    history.add(url);

                    System.out.println("Website Added Successfully.");
                    break;

                case 2:
                    if (history.isEmpty()) {
                        System.out.println("Browsing History is Empty.");
                    } else {
                        System.out.println("\nBrowsing History:");

                        for (String website : history) {
                            System.out.println(website);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter URL to Remove: ");
                    String removeUrl = sc.nextLine();

                    if (history.remove(removeUrl)) {
                        System.out.println("URL Removed Successfully.");
                    } else {
                        System.out.println("URL Not Found.");
                    }
                    break;

                case 4:
                    if (history.isEmpty()) {
                        System.out.println("Browsing History is Empty.");
                    } else {
                        System.out.println(
                            "Most Recently Visited Website: "
                            + history.getLast()
                        );
                    }
                    break;

                case 5:
                    history.clear();

                    System.out.println("Complete Browsing History Cleared.");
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
