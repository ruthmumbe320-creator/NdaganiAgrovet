
package com.ndagani;

import com.ndagani.dao.UserDAO;
import com.ndagani.dao.UserDAOImpl;
import com.ndagani.dao.ProductDAO;
import com.ndagani.dao.ProductDAOImpl;
import com.ndagani.dao.SalesDAO;
import com.ndagani.dao.SalesDAOImpl;

import com.ndagani.model.User;
import com.ndagani.model.Product;
import com.ndagani.model.Sale;
import com.ndagani.model.SaleItem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDateTime;
import java.util.List;

public class DaoTest {

    public static void main(String[] args) {

        try {
            UserDAO userDAO = new UserDAOImpl();
            ProductDAO productDAO = new ProductDAOImpl();
            SalesDAO salesDAO = new SalesDAOImpl();

            System.out.println("TESTING DATABASE ACCESS...");

            // Test 1: Find a user.
            User user = userDAO.findByUsername("cashier1");

            if (user == null) {
                throw new Exception("cashier1 was not found.");
            }

            System.out.println("User DAO: PASSED");

            // Test 2: Retrieve products.
            List<Product> products = productDAO.findAll();

            if (products.isEmpty()) {
                throw new Exception("No products found.");
            }

            System.out.println("Product DAO: PASSED");
            System.out.println("Products found: " + products.size());

            // Test 3: Test transaction rollback.
            Product product = products.get(0);

            int originalStock = product.getStock();

            int excessiveQuantity = originalStock + 1;

            Sale testSale = new Sale(
                    0,
                    user.getUserId(),
                    LocalDateTime.now(),
                    "CASH",
                    null,
                    product.getUnitPrice() * excessiveQuantity
            );

            SaleItem testItem = new SaleItem(
                    0,
                    product.getProductId(),
                    excessiveQuantity,
                    product.getUnitPrice() * excessiveQuantity
            );

            int salesBefore = getSalesCount();

            try {
                salesDAO.saveSale(
                        testSale,
                        List.of(testItem)
                );

                throw new Exception(
                        "ERROR: Excessive stock sale was accepted!"
                );

            } catch (java.sql.SQLException e) {

                System.out.println(
                        "Insufficient stock correctly rejected."
                );
            }

            // Verify that the transaction rolled back.
            Product updatedProduct =
                    productDAO.findById(product.getProductId());

            int salesAfter = getSalesCount();

            if (updatedProduct.getStock() != originalStock) {
                throw new Exception(
                        "Stock rollback failed!"
                );
            }

            if (salesAfter != salesBefore) {
                throw new Exception(
                        "Sales rollback failed!"
                );
            }

            System.out.println("Stock rollback: PASSED");
            System.out.println("Sales rollback: PASSED");

            System.out.println("-------------------------");
            System.out.println("ALL DAO TESTS COMPLETED!");

        } catch (Exception e) {
            System.out.println("TEST FAILED!");
            e.printStackTrace();
        }
    }

    private static int getSalesCount() throws Exception {

        String sql = "SELECT COUNT(*) FROM sales";

        try (Connection con = Database.connect();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            rs.next();
            return rs.getInt(1);
        }
    }
}
