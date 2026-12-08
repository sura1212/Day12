
import java.util.*;

public class CustomerService {
    public static void main(String[] args) {

        Queue<Integer> queue = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n--- Customer Service Token Management ---");
            System.out.println("1. Add Customer Token");
            System.out.println("2. Process Customer");
            System.out.println("3. Display Next Customer");
            System.out.println("4. Display Pending Tokens");
            System.out.println("5. Total Pending Customers");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter customer token number: ");
                    int token = sc.nextInt();

                    queue.offer(token);
                    System.out.println("Token added successfully!");
                    break;

                case 2:
                    if (queue.isEmpty()) {
                        System.out.println("No customers waiting.");
                    } else {
                        int processed = queue.poll();
                        System.out.println("Customer with token "
                                + processed + " has been processed.");
                    }
                    break;

                case 3:
                    if (queue.isEmpty()) {
                        System.out.println("No customers waiting.");
                    } else {
                        System.out.println("Next customer token: "
                                + queue.peek());
                    }
                    break;

                case 4:
                    if (queue.isEmpty()) {
                        System.out.println("No pending tokens.");
                    } else {
                        System.out.println("Pending customer tokens: "
                                + queue);
                    }
                    break;

                case 5:
                    System.out.println("Total pending customers: "
                            + queue.size());
                    break;

                case 6:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
