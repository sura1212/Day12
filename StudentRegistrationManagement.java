
import java.util.LinkedHashMap;
import java.util.Scanner;

public class StudentRegistrationManagement {

    public static void main(String[] args) {

        LinkedHashMap<Integer, String> students = new LinkedHashMap<>();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Student Registration Menu =====");
            System.out.println("1. Add Student Registration");
            System.out.println("2. Remove Cancelled Registration");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Display Students in Registration Order");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if (students.containsKey(id)) {
                        System.out.println("Student ID Already Registered.");
                    } else {
                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine();

                        students.put(id, name);

                        System.out.println("Student Registered Successfully.");
                    }
                    break;

                case 2:
                    System.out.print("Enter Student ID to Remove: ");
                    int removeId = sc.nextInt();

                    if (students.containsKey(removeId)) {
                        students.remove(removeId);
                        System.out.println("Registration Cancelled Successfully.");
                    } else {
                        System.out.println("Student ID Not Found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID to Search: ");
                    int searchId = sc.nextInt();

                    if (students.containsKey(searchId)) {
                        System.out.println("Student ID: " + searchId);
                        System.out.println("Student Name: " + students.get(searchId));
                    } else {
                        System.out.println("Student Not Found.");
                    }
                    break;

                case 4:
                    if (students.isEmpty()) {
                        System.out.println("No Student Registrations Available.");
                    } else {
                        System.out.println("\nStudent Registration Order:");

                        for (Integer studentId : students.keySet()) {
                            System.out.println(
                                "Student ID: " + studentId +
                                " | Student Name: " + students.get(studentId)
                            );
                        }
                    }
                    break;

                case 5:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}
