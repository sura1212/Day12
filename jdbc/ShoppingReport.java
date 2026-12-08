import java.sql.*;

public class ShoppingReport {

    static final String URL = "jdbc:mysql://localhost:3306/online_shopping";
    static final String USER = "root";
    static final String PASSWORD = "admin@123456";

    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);

            System.out.println("===== Customer Names With Purchased Products =====");

            String query1 =
                    "SELECT c.customer_name, p.product_name " +
                    "FROM customers1 c " +
                    "INNER JOIN orders o ON c.customer_id = o.customer_id " +
                    "INNER JOIN products p ON o.product_id = p.product_id";

            PreparedStatement ps1 = con.prepareStatement(query1);
            ResultSet rs1 = ps1.executeQuery();

            while (rs1.next()) {
                System.out.println(
                        rs1.getString("customer_name")
                                + " -> "
                                + rs1.getString("product_name"));
            }

            System.out.println("\n===== Product Names, Quantities and Total Amounts =====");

            String query2 =
                    "SELECT p.product_name, o.quantity, o.total_amount " +
                    "FROM products p " +
                    "INNER JOIN orders o ON p.product_id = o.product_id";

            PreparedStatement ps2 = con.prepareStatement(query2);
            ResultSet rs2 = ps2.executeQuery();

            while (rs2.next()) {
                System.out.println(
                        rs2.getString("product_name")
                                + " | Qty: "
                                + rs2.getInt("quantity")
                                + " | Amount: "
                                + rs2.getDouble("total_amount"));
            }

            System.out.println("\n===== All Customers Including Those Without Orders =====");

            String query3 =
                    "SELECT c.customer_name, o.order_id " +
                    "FROM customers1 c " +
                    "LEFT JOIN orders o ON c.customer_id = o.customer_id";

            PreparedStatement ps3 = con.prepareStatement(query3);
            ResultSet rs3 = ps3.executeQuery();

            while (rs3.next()) {
                System.out.println(
                        rs3.getString("customer_name")
                                + " | Order ID: "
                                + rs3.getString("order_id"));
            }

            System.out.println("\n===== Total Orders For Each Customer =====");

            String query4 =
                    "SELECT c.customer_name, COUNT(o.order_id) AS total_orders " +
                    "FROM customers1 c " +
                    "LEFT JOIN orders o ON c.customer_id = o.customer_id " +
                    "GROUP BY c.customer_id, c.customer_name";

            PreparedStatement ps4 = con.prepareStatement(query4);
            ResultSet rs4 = ps4.executeQuery();

            while (rs4.next()) {
                System.out.println(
                        rs4.getString("customer_name")
                                + " -> "
                                + rs4.getInt("total_orders")
                                + " Orders");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}