
package com.ndagani.model;

public class SaleItem {

    private int saleId;
    private int productId;
    private int quantity;
    private double lineTotal;

    public SaleItem(int saleId, int productId,
                    int quantity, double lineTotal) {
        this.saleId = saleId;
        this.productId = productId;
        this.quantity = quantity;
        this.lineTotal = lineTotal;
    }

    public int getSaleId() {
        return saleId;
    }

    public int getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getLineTotal() {
        return lineTotal;
    }
}
