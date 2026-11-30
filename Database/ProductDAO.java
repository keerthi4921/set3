package Database;
import java.sql.*;
import java.util.Scanner;

public class ProductDAO {

    public static void addProduct(Scanner sc)
            throws SQLException {

        System.out.print("Enter product ID: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Enter product name: ");
        String name = sc.nextLine();

        System.out.print("Enter category: ");
        String category = sc.nextLine();

        System.out.print("Enter price: ");
        double price = Double.parseDouble(sc.nextLine());

        System.out.print("Enter stock quantity: ");
        int stock = Integer.parseInt(sc.nextLine());

        String sql = "INSERT INTO products VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, category);
            ps.setDouble(4, price);
            ps.setInt(5, stock);

            ps.executeUpdate();
            System.out.println("Product added successfully");
        }
    }

    public static void viewProducts() throws SQLException {
        String sql = "SELECT * FROM products";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                    rs.getInt("product_id") + " | " +
                    rs.getString("product_name") + " | " +
                    rs.getString("category") + " | " +
                    rs.getDouble("price") + " | " +
                    rs.getInt("stock_quantity")
                );
            }
        }
    }

    public static void updateProduct(Scanner sc)
            throws SQLException {

        System.out.print("Enter product ID: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Enter new price: ");
        double price = Double.parseDouble(sc.nextLine());

        String sql =
            "UPDATE products SET price = ? WHERE product_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, price);
            ps.setInt(2, id);

            System.out.println(ps.executeUpdate() + " row(s) updated");
        }
    }

    public static void deleteProduct(Scanner sc)
            throws SQLException {

        System.out.print("Enter product ID: ");
        int id = Integer.parseInt(sc.nextLine());

        String sql = "DELETE FROM products WHERE product_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            System.out.println(ps.executeUpdate() + " row(s) deleted");
        }
    }
}