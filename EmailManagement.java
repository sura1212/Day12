
import java.util.HashSet;
import java.util.Scanner;

public class EmailManagement {

    public static void main(String[] args) {

        HashSet<String> emails = new HashSet<>();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Email Management Menu =====");
            System.out.println("1. Add Email Address");
            System.out.println("2. Search Email Address");
            System.out.println("3. Remove Email Address");
            System.out.println("4. Display All Email Addresses");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    System.out.print("Enter Email Address: ");
                    String email = sc.nextLine();

                    if (emails.add(email)) {
                        System.out.println("Email Added Successfully.");
                    } else {
                        System.out.println("Email Already Exists. Duplicate Not Allowed.");
                    }
                    break;

                case 2:
                    System.out.print("Enter Email to Search: ");
                    String searchEmail = sc.nextLine();

                    if (emails.contains(searchEmail)) {
                        System.out.println("Email Found Successfully.");
                    } else {
                        System.out.println("Email Not Found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Email to Remove: ");
                    String removeEmail = sc.nextLine();

                    if (emails.remove(removeEmail)) {
                        System.out.println("Email Removed Successfully.");
                    } else {
                        System.out.println("Email Not Found.");
                    }
                    break;

                case 4:
                    if (emails.isEmpty()) {
                        System.out.println("No Email Addresses Available.");
                    } else {
                        System.out.println("\nAll Unique Email Addresses:");

                        for (String e : emails) {
                            System.out.println(e);
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting Email Management System.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}
