package service;

import enums.Color;
import model.Category;
import model.Product;
import repository.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProductService {
    public List<Product> getAllProduct() {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT p.id, p.name, p.price, p.quantity, p.color, p.description, c.id AS category_id, c.name AS category_name FROM products p JOIN categories c ON p.category_id = c.id;";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Product product = new Product();
                product.setId(rs.getInt("id"));
                product.setName(rs.getString("name"));
                product.setPrice(rs.getDouble("price"));
                product.setQuantity(rs.getInt("quantity"));
                product.setDescription(rs.getString("description"));
                product.setColor(Color.fromDb(rs.getString("color")));

                Category category = new Category();
                category.setId(rs.getInt("category_id"));
                category.setName(rs.getString("category_name"));
                product.setCategory(category);

                products.add(product);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return products;
    }

    public List<Category> getAllCategories() {
        List<Category> categories = new ArrayList<>();

        String sql = "SELECT id, name FROM categories";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Category c = new Category();
                c.setId(rs.getInt("id"));
                c.setName(rs.getString("name"));

                categories.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return categories;
    }

    public void addProduct(String name,
                           double price,
                           int quantity,
                           String colorStr,
                           int categoryId) {

        String sql = """
        INSERT INTO products
        (name, price, quantity, color, description, category_id)
        VALUES (?, ?, ?, ?, ?, ?)
    """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setDouble(2, price);
            ps.setInt(3, quantity);

            // enum mapping
            Color color = Color.valueOf(colorStr.toUpperCase());
            ps.setString(4, color.getValue()); // lưu DB = BLACK/BLUE...

            ps.setString(5, null); // description chưa có input
            ps.setInt(6, categoryId);

            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void deleteProduct(int id) {
        String sql = "DELETE FROM products WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<Product> searchProducts(String name, Double price) {
        List<Product> products = new ArrayList<>();

        StringBuilder sql = new StringBuilder("""
        SELECT p.id, p.name, p.price, p.quantity, p.color,
               p.description,
               c.id AS category_id, c.name AS category_name
        FROM products p
        JOIN categories c ON p.category_id = c.id
        WHERE 1=1
    """);

        if (name != null && !name.isEmpty()) {
            sql.append(" AND p.name LIKE ?");
        }

        if (price != null) {
            sql.append(" AND p.price BETWEEN ? AND ?");
        }

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {

            int index = 1;

            if (name != null && !name.isEmpty()) {
                ps.setString(index++, "%" + name + "%");
            }

            if (price != null) {
                double min = price * 0.9;
                double max = price * 1.1;

                ps.setDouble(index++, min);
                ps.setDouble(index++, max);
            }

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Product p = new Product();

                p.setId(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setPrice(rs.getDouble("price"));
                p.setQuantity(rs.getInt("quantity"));
                p.setColor(Color.valueOf(rs.getString("color")));
                p.setDescription(rs.getString("description"));

                Category c = new Category();
                c.setId(rs.getInt("category_id"));
                c.setName(rs.getString("category_name"));

                p.setCategory(c);

                products.add(p);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return products;
    }
}
