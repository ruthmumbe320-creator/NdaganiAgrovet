
package com.ndagani.dao;

import com.ndagani.Database;
import com.ndagani.model.Sale;
import com.ndagani.model.SaleItem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Statement;
import java.sql.Date;

import java.time.LocalDate;
import java.util.List;

/**
 * JDBC implementation of SalesDAO.
 */
public class SalesDAOImpl implements SalesDAO {

    /**
     * Saves a sale, its items and updates product stock
     * inside one database transaction.
     *
     * @param sale sale information
     * @param items products and quantities being sold
     * @throws SQLException if saving fails or stock is insufficient
     */
    @Override
    public void saveSale(Sale sale, List<SaleItem> items)
            throws SQLException {

        String saleSql = """
                INSERT INTO sales
                (user_id, sale_time, payment_method, mpesa_code, total)
                VALUES (?, ?, ?, ?, ?)
                """;

        String itemSql = """
                INSERT INTO sale_items
                (sale_id, product_id, quantity, line_total)
                VALUES (?, ?, ?, ?)
                """;

        String stockSql = """
                UPDATE products
                SET stock = stock - ?
                WHERE product_id = ? AND stock >= ?
                """;

        try (Connection con = Database.connect()) {

            con.setAutoCommit(false);

            try {
                int generatedSaleId;

                // Insert the main sale record.
                try (PreparedStatement ps = con.prepareStatement(
                        saleSql, Statement.RETURN_GENERATED_KEYS)) {

                    ps.setInt(1, sale.getUserId());
                    ps.setTimestamp(
                            2, Timestamp.valueOf(sale.getSaleTime()));
                    ps.setString(3, sale.getPaymentMethod());
                    ps.setString(4, sale.getMpesaCode());
                    ps.setDouble(5, sale.getTotal());

                    ps.executeUpdate();

                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        if (!keys.next()) {
                            throw new SQLException(
                                    "Could not obtain the sale ID."
                            );
                        }

                        generatedSaleId = keys.getInt(1);
                    }
                }

                // Insert every sale item and reduce its stock.
                try (PreparedStatement itemPs =
                             con.prepareStatement(itemSql);
                     PreparedStatement stockPs =
                             con.prepareStatement(stockSql)) {

                    for (SaleItem item : items) {

                        if (item.getQuantity() <= 0) {
                            throw new SQLException(
                                    "Sale quantity must be positive."
                            );
                        }

                        // Check and reduce available stock.
                        stockPs.setInt(1, item.getQuantity());
                        stockPs.setInt(2, item.getProductId());
                        stockPs.setInt(3, item.getQuantity());

                        int updatedRows = stockPs.executeUpdate();

                        if (updatedRows == 0) {
                            throw new SQLException(
                                    "Insufficient stock for product ID: "
                                    + item.getProductId()
                            );
                        }

                        // Insert the sale item.
                        itemPs.setInt(1, generatedSaleId);
                        itemPs.setInt(2, item.getProductId());
                        itemPs.setInt(3, item.getQuantity());
                        itemPs.setDouble(4, item.getLineTotal());

                        itemPs.executeUpdate();
                    }
                }

                // Commit only after every operation succeeds.
                con.commit();

            } catch (SQLException e) {

                // Undo all operations if any step fails.
                try {
                    con.rollback();
                } catch (SQLException rollbackError) {
                    e.addSuppressed(rollbackError);
                }

                throw e;
            }
        }
    }

    /**
     * Calculates the total sales amount for a given date.
     *
     * @param date date to calculate
     * @return total sales amount
     * @throws SQLException if a database error occurs
     */
    @Override
    public double getDailyTotal(LocalDate date)
            throws SQLException {

        String sql = """
                SELECT COALESCE(SUM(total), 0)
                FROM sales
                WHERE sale_time >= ?
                AND sale_time < ?
                """;

        try (Connection con = Database.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setTimestamp(
                    1, Timestamp.valueOf(date.atStartOfDay()));

            ps.setTimestamp(
                    2, Timestamp.valueOf(date.plusDays(1).atStartOfDay()));

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getDouble(1);
                }
            }
        }

        return 0.0;
    }
}
