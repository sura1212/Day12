
import java.util.ArrayList;
import java.util.Scanner;

class Shopping {
    String name;
    double price;
    int quantity;

    Shopping(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    double getTotal() {
        return price * quantity;
    }

    
}

public class ShoppingCartManagement {

    public static void main(String[] args) {

        ArrayList<Shopping> shopping = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Shopping Cart Menu =====");
            System.out.println("1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. Update Product Quantity");
            System.out.println("4. Calculate Total Amount");
            System.out.println("5. Display Shopping Cart");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    System.out.print("Enter Product Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();
                    sc.nextLine();

                    shopping.add(new Shopping(name, price, quantity));

                    System.out.println("Product Added Successfully.");
                    break;

                case 2:
                    System.out.print("Enter Product Name to Remove: ");
                    String removeName = sc.nextLine();

                    boolean removed = false;

                    for (int i = 0; i < shopping.size(); i++) {

                        if (shopping.get(i).name.equalsIgnoreCase(removeName)) {

                            shopping.remove(i);
                            removed = true;

                            System.out.println("Product Removed Successfully.");
                            break;
                        }
                    }

                    if (!removed) {
                        System.out.println("Product Not Found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Product Name: ");
                    String updateName = sc.nextLine();

                    boolean found = false;

                    for (Shopping p : shopping) {

                        if (p.name.equalsIgnoreCase(updateName)) {

                            System.out.print("Enter New Quantity: ");
                            p.quantity = sc.nextInt();
                            sc.nextLine();

                            found = true;

                            System.out.println("Quantity Updated Successfully.");
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Product Not Found.");
                    }
                    break;

                case 4:
                    double totalAmount = 0;

                    for (Shopping p : shopping) {
                        totalAmount += p.getTotal();
                    }

                    System.out.println("Total Cart Amount = " + totalAmount);
                    break;

                case 5:
                    if (shopping.isEmpty()) {
                        System.out.println("Cart is Empty.");
                    } else {

                        System.out.println("\nShopping Cart:");

                        for (Shopping p : shopping) {
                            System.out.println(p);
                        }
                    }
                    break;

                case 6:
                    System.out.println("Thank You for Shopping!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}
