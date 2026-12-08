
import java.util.Stack;
import java.util.Scanner;

public class UndoOperationManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Stack<String> operations = new Stack<>();

        int choice;

        do {
            System.out.println("\n--- Text Editor Undo Management ---");
            System.out.println("1. Add Operation");
            System.out.println("2. Undo Operation");
            System.out.println("3. Display Operation History");
            System.out.println("4. Display Last Operation");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter operation: ");
                    String operation = sc.nextLine();

                    operations.push(operation);
                    System.out.println("Operation added successfully.");
                    break;

                case 2:
                    if (operations.isEmpty()) {
                        System.out.println("No operations available to undo.");
                    } else {
                        String undone = operations.pop();
                        System.out.println("Undo operation: " + undone);
                    }
                    break;

                case 3:
                    if (operations.isEmpty()) {
                        System.out.println("Operation history is empty.");
                    } else {
                        System.out.println("Operation History: " + operations);
                    }
                    break;

                case 4:
                    if (operations.isEmpty()) {
                        System.out.println("No last operation available.");
                    } else {
                        System.out.println("Last Operation: " + operations.peek());
                    }
                    break;

                case 5:
                    System.out.println("Exiting application...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
