import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int id;
    String name;
    double marks;
    String dep;

    Student(int id, String name, double marks, String dep) {
        this.id = id;
        this.name = name;
        this.marks = marks;
        this.dep = dep;
    }


}

public class StudentRecordManagement {
    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        do {
            System.out.println("\n-------------------------------------");
            System.out.println("1. Insert Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Display Students Above 80 Marks");
            System.out.println("7. Exit");
            System.out.print("Enter Choice: ");

            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    students.add(new Student(id, name, marks, department));
                    System.out.println("Student Added Successfully.");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No Student Records Found.");
                    } else {
                        for (Student s : students) {
                            System.out.println(s);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID to Search: ");
                    int searchId = sc.nextInt();

                    boolean found = false;

                    for (Student s : students) {
                        if (s.id == searchId) {
                            System.out.println("Student Found:");
                            System.out.println(s);
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student Not Found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Student ID to Update Marks: ");
                    int updateId = sc.nextInt();

                    found = false;

                    for (Student s : students) {
                        if (s.id == updateId) {
                            System.out.print("Enter New Marks: ");
                            s.marks = sc.nextDouble();
                            System.out.println("Marks Updated Successfully.");
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student Not Found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter Student ID to Delete: ");
                    int deleteId = sc.nextInt();

                    found = false;

                    for (int i = 0; i < students.size(); i++) {
                        if (students.get(i).id == deleteId) {
                            students.remove(i);
                            System.out.println("Student Deleted Successfully.");
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student Not Found.");
                    }
                    break;

                case 6:
                    found = false;
                    System.out.println("Students Scoring Above 80 Marks:");

                    for (Student s : students) {
                        if (s.marks > 80) {
                            System.out.println(s);
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No Students Found.");
                    }
                    break;

                case 7:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }

        } while (true);
    }
}