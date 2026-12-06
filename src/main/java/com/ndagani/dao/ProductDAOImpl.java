
package com.ndagani.dao;

import com.ndagani.Database;
import com.ndagani.model.Product;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * JDBC implementation of ProductDAO.
 */
public class ProductDAOImpl implements ProductDAO {

    /**
     * Retrieves all products.
     */
    @Override
    public List<Product> findAll() throws SQLException {

        String sql = "SELECT * FROM products ORDER BY name";
        List<Product> products = new ArrayList<>();

        try (Connection con = Database.connect();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                products.add(mapProduct(rs));
            }
        }

        return products;
    }

    /**
     * Searches products by name or category.
     */
    @Override
    public List<Product> search(String keyword)
            throws SQLException {

        String sql = """
                SELECT * FROM products
                WHERE name LIKE ? OR category LIKE ?
                ORDER BY name
                """;

        List<Product> products = new ArrayList<>();

        try (Connection con = Database.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String searchValue = "%" + keyword + "%";
            ps.setString(1, searchValue);
            ps.setString(2, searchValue);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    products.add(mapProduct(rs));
                }
            }
        }

        return products;
    }

    /**
     * Finds a product using its ID.
     */
    @Override
    public Product findById(int productId)
            throws SQLException {

        String sql = """
                SELECT * FROM products
                WHERE product_id = ?
                """;

        try (Connection con = Database.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapProduct(rs);
                }
            }
        }

        return null;
    }

    /**
     * Adds a new product.
     */
    @Override
    public void add(Product product) throws SQLException {

        String sql = """
                INSERT INTO products
                (name, category, unit_price, stock, reorder_level)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection con = Database.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, product.getName());
            ps.setString(2, product.getCategory());
            ps.setDouble(3, product.getUnitPrice());
            ps.setInt(4, product.getStock());
            ps.setInt(5, product.getReorderLevel());

            ps.executeUpdate();
        }
    }

    /**
     * Updates an existing product.
     */
    @Override
    public void update(Product product) throws SQLException {

        String sql = """
                UPDATE products
                SET name = ?, category = ?, unit_price = ?,
                    stock = ?, reorder_level = ?
                WHERE product_id = ?
                """;

        try (Connection con = Database.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, product.getName());
            ps.setString(2, product.getCategory());
            ps.setDouble(3, product.getUnitPrice());
            ps.setInt(4, product.getStock());
            ps.setInt(5, product.getReorderLevel());
            ps.setInt(6, product.getProductId());

            ps.executeUpdate();
        }
    }

    /**
     * Deletes a product using its ID.
     */
    @Override
    public void delete(int productId) throws SQLException {

        String sql = """
                DELETE FROM products
                WHERE product_id = ?
                """;

        try (Connection con = Database.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, productId);
            ps.executeUpdate();
        }
    }

    /**
     * Updates a product's selling price.
     */
    @Override
    public void updatePrice(int productId, double newPrice)
            throws SQLException {

        String sql = """
                UPDATE products
                SET unit_price = ?
                WHERE product_id = ?
                """;

        try (Connection con = Database.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, newPrice);
            ps.setInt(2, productId);

            ps.executeUpdate();
        }
    }

    /**
     * Converts a database row into a Product object.
     */
    private Product mapProduct(ResultSet rs)
            throws SQLException {

        return new Product(
                rs.getInt("product_id"),
                rs.getString("name"),
                rs.getString("category"),
                rs.getDouble("unit_price"),
                rs.getInt("stock"),
                rs.getInt("reorder_level")
        );
    }
}
