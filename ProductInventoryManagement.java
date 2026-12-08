
import java.util.HashMap;
import java.util.Scanner;

class Product {
    String name;
    double price;
    int quantity;

    Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    double getTotalValue() {
        return price * quantity;
    }

    @Override
    public String toString() {
        return "Name: " + name +
               " | Price: Rs." + price +
               " | Quantity: " + quantity;
    }
}

public class ProductInventoryManagement {

    public static void main(String[] args) {

        HashMap<Integer, Product> inventory = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Product Inventory Menu =====");
            System.out.println("1. Add Product");
            System.out.println("2. Update Stock Quantity");
            System.out.println("3. Search Product by ID");
            System.out.println("4. Display Products with Stock Below 10");
            System.out.println("5. Calculate Total Inventory Value");
            System.out.println("6. Display All Products");
            System.out.println("7. Exit");

            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    if (inventory.containsKey(id)) {
                        System.out.println("Product ID Already Exists.");
                    } else {
                        System.out.print("Enter Product Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Product Price: ");
                        double price = sc.nextDouble();

                        System.out.print("Enter Stock Quantity: ");
                        int quantity = sc.nextInt();

                        inventory.put(id, new Product(name, price, quantity));

                        System.out.println("Product Added Successfully.");
                    }
                    break;

                case 2:
                    System.out.print("Enter Product ID: ");
                    int updateId = sc.nextInt();

                    if (inventory.containsKey(updateId)) {

                        System.out.print("Enter New Stock Quantity: ");
                        int newQuantity = sc.nextInt();

                        inventory.get(updateId).quantity = newQuantity;

                        System.out.println("Stock Updated Successfully.");

                    } else {
                        System.out.println("Product Not Found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Product ID to Search: ");
                    int searchId = sc.nextInt();

                    if (inventory.containsKey(searchId)) {

                        System.out.println("Product ID: " + searchId);
                        System.out.println(inventory.get(searchId));

                    } else {
                        System.out.println("Product Not Found.");
                    }
                    break;

                case 4:
                    boolean found = false;

                    System.out.println("\nProducts with Stock Below 10:");

                    for (Integer productId : inventory.keySet()) {

                        Product p = inventory.get(productId);

                        if (p.quantity < 10) {

                            System.out.println("Product ID: " + productId);
                            System.out.println(p);

                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No Low Stock Products Found.");
                    }
                    break;

                case 5:
                    double totalValue = 0;

                    for (Product p : inventory.values()) {
                        totalValue += p.getTotalValue();
                    }

                    System.out.println("Total Inventory Value = Rs." + totalValue);
                    break;

                case 6:
                    if (inventory.isEmpty()) {
                        System.out.println("Inventory is Empty.");
                    } else {

                        System.out.println("\nAll Product Details:");

                        for (Integer productId : inventory.keySet()) {

                            System.out.println("Product ID: " + productId);
                            System.out.println(inventory.get(productId));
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
