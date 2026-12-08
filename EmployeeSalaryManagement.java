
import java.util.HashMap;
import java.util.Scanner;

class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Name: " + name + " | Salary: Rs." + salary;
    }
}

public class EmployeeSalaryManagement {

    public static void main(String[] args) {

        HashMap<Integer, Employee> employees = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Employee Salary Management =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Search Employee");
            System.out.println("3. Update Employee Salary");
            System.out.println("4. Remove Employee");
            System.out.println("5. Display Employees Earning Above 50000");
            System.out.println("6. Display All Employees");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if (employees.containsKey(id)) {
                        System.out.println("Employee ID Already Exists.");
                    } else {
                        System.out.print("Enter Employee Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Employee Salary: ");
                        double salary = sc.nextDouble();

                        employees.put(id, new Employee(name, salary));

                        System.out.println("Employee Added Successfully.");
                    }
                    break;

                case 2:
                    System.out.print("Enter Employee ID to Search: ");
                    int searchId = sc.nextInt();

                    if (employees.containsKey(searchId)) {
                        System.out.println("Employee ID: " + searchId);
                        System.out.println(employees.get(searchId));
                    } else {
                        System.out.println("Employee Not Found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Employee ID: ");
                    int updateId = sc.nextInt();

                    if (employees.containsKey(updateId)) {
                        System.out.print("Enter New Salary: ");
                        double newSalary = sc.nextDouble();

                        employees.get(updateId).salary = newSalary;

                        System.out.println("Salary Updated Successfully.");
                    } else {
                        System.out.println("Employee Not Found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Employee ID to Remove: ");
                    int removeId = sc.nextInt();

                    if (employees.remove(removeId) != null) {
                        System.out.println("Employee Removed Successfully.");
                    } else {
                        System.out.println("Employee Not Found.");
                    }
                    break;

                case 5:
                    boolean found = false;

                    System.out.println("\nEmployees Earning Above Rs.50000:");

                    for (Integer empId : employees.keySet()) {

                        Employee emp = employees.get(empId);

                        if (emp.salary > 50000) {
                            System.out.println("Employee ID: " + empId);
                            System.out.println(emp);
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No Employees Found.");
                    }
                    break;

                case 6:
                    if (employees.isEmpty()) {
                        System.out.println("No Employee Records Available.");
                    } else {
                        System.out.println("\nAll Employee Records:");

                        for (Integer empId : employees.keySet()) {
                            System.out.println("Employee ID: " + empId);
                            System.out.println(employees.get(empId));
                        }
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
