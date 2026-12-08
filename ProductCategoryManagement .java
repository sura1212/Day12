
import java.util.TreeSet;
import java.util.Scanner;

public class ProductCategoryManagement {

    public static void main(String[] args) {

        TreeSet<String> categories = new TreeSet<>();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Product Category Menu =====");
            System.out.println("1. Add Product Category");
            System.out.println("2. Display All Categories");
            System.out.println("3. Search Category");
            System.out.println("4. Remove Category");
            System.out.println("5. Display First and Last Category");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    System.out.print("Enter Category Name: ");
                    String category = sc.nextLine();

                    if (categories.add(category)) {
                        System.out.println("Category Added Successfully.");
                    } else {
                        System.out.println("Category Already Exists.");
                    }
                    break;

                case 2:
                    if (categories.isEmpty()) {
                        System.out.println("No Categories Available.");
                    } else {
                        System.out.println("\nProduct Categories:");

                        for (String c : categories) {
                            System.out.println(c);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Category to Search: ");
                    String searchCategory = sc.nextLine();

                    if (categories.contains(searchCategory)) {
                        System.out.println("Category Found Successfully.");
                    } else {
                        System.out.println("Category Not Found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Category to Remove: ");
                    String removeCategory = sc.nextLine();

                    if (categories.remove(removeCategory)) {
                        System.out.println("Category Removed Successfully.");
                    } else {
                        System.out.println("Category Not Found.");
                    }
                    break;

                case 5:
                    if (categories.isEmpty()) {
                        System.out.println("No Categories Available.");
                    } else {
                        System.out.println("First Category: " + categories.first());
                        System.out.println("Last Category: " + categories.last());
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
