
package com.ndagani.dao;

import com.ndagani.model.Sale;
import com.ndagani.model.SaleItem;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

/**
 * Defines database operations for sales.
 */
public interface SalesDAO {

    /**
     * Saves a sale and its items while updating product stock.
     * All operations must succeed or the transaction is rolled back.
     */
    void saveSale(Sale sale, List<SaleItem> items)
            throws SQLException;

    /**
     * Calculates the total sales amount for a given date.
     */
    double getDailyTotal(LocalDate date) throws SQLException;
}
