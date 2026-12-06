
package com.ndagani.dao;

import com.ndagani.model.Product;
import java.sql.SQLException;
import java.util.List;

/**
 * Defines database operations for products.
 */
public interface ProductDAO {

    /**
     * Retrieves all products.
     */
    List<Product> findAll() throws SQLException;

    /**
     * Searches products by name or category.
     */
    List<Product> search(String keyword) throws SQLException;

    /**
     * Finds a product using its ID.
     */
    Product findById(int productId) throws SQLException;

    /**
     * Adds a new product.
     */
    void add(Product product) throws SQLException;

    /**
     * Updates an existing product.
     */
    void update(Product product) throws SQLException;

    /**
     * Deletes a product using its ID.
     */
    void delete(int productId) throws SQLException;

    /**
     * Updates a product's selling price.
     */
    void updatePrice(int productId, double newPrice)
            throws SQLException;
}
