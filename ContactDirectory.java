
import java.util.HashMap;
import java.util.Scanner;

public class ContactDirectory {

    public static void main(String[] args) {

        HashMap<String, String> contacts = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Contact Directory =====");
            System.out.println("1. Add Contact");
            System.out.println("2. Search Contact");
            System.out.println("3. Update Mobile Number");
            System.out.println("4. Delete Contact");
            System.out.println("5. Display All Contacts");
            System.out.println("6. Check Contact Exists");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    System.out.print("Enter Contact Name: ");
                    String name = sc.nextLine();

                    if (contacts.containsKey(name)) {
                        System.out.println("Contact Already Exists.");
                    } else {
                        System.out.print("Enter Mobile Number: ");
                        String mobile = sc.nextLine();

                        contacts.put(name, mobile);
                        System.out.println("Contact Added Successfully.");
                    }
                    break;

                case 2:
                    System.out.print("Enter Contact Name: ");
                    String searchName = sc.nextLine();

                    if (contacts.containsKey(searchName)) {
                        System.out.println("Mobile Number: "
                                + contacts.get(searchName));
                    } else {
                        System.out.println("Contact Not Found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Contact Name: ");
                    String updateName = sc.nextLine();

                    if (contacts.containsKey(updateName)) {
                        System.out.print("Enter New Mobile Number: ");
                        String newMobile = sc.nextLine();

                        contacts.put(updateName, newMobile);
                        System.out.println("Mobile Number Updated Successfully.");
                    } else {
                        System.out.println("Contact Not Found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Contact Name to Delete: ");
                    String deleteName = sc.nextLine();

                    if (contacts.containsKey(deleteName)) {
                        contacts.remove(deleteName);
                        System.out.println("Contact Deleted Successfully.");
                    } else {
                        System.out.println("Contact Not Found.");
                    }
                    break;

                case 5:
                    if (contacts.isEmpty()) {
                        System.out.println("Contact Directory is Empty.");
                    } else {
                        System.out.println("\nAll Contacts:");

                        for (String contact : contacts.keySet()) {
                            System.out.println(
                                "Name: " + contact +
                                " | Mobile: " + contacts.get(contact)
                            );
                        }
                    }
                    break;

                case 6:
                    System.out.print("Enter Contact Name: ");
                    String checkName = sc.nextLine();

                    if (contacts.containsKey(checkName)) {
                        System.out.println("Contact Already Exists.");
                    } else {
                        System.out.println("Contact Does Not Exist.");
                    }
                    break;

                case 7:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}
