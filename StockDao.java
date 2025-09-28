package com.wipro.sales.dao;

import java.util.ArrayList;
import com.wipro.sales.bean.Product;

public class StockDao {
    private ArrayList<Product> stockList = new ArrayList<>();
    private static int productCounter = 1001;

    // ✅ Generate Product ID (first 2 letters of name + counter)
    public String generateProductID(String productName) {
        return productName.substring(0, 2).toUpperCase() + productCounter++;
    }

    // ✅ Insert product into list
    public boolean insertStock(Product product) {
        stockList.add(product);
        return true;
    }

    // ✅ Delete a product by ID
    public boolean deleteStock(String productID) {
        return stockList.removeIf(p -> p.getProductID().equals(productID));
    }

    // ✅ Get a product by ID
    public Product getStock(String productID) {
        for (Product p : stockList) {
            if (p.getProductID().equals(productID)) return p;
        }
        return null;
    }

    // ✅ Update stock after a sale
    public void updateStock(String productID, int soldQty) {
        Product p = getStock(productID);
        if (p != null) {
            p.setQuantityOnHand(p.getQuantityOnHand() - soldQty);
        }
    }

    // ✅ Get all stock (used in reports)
    public ArrayList<Product> getAllStock() {
        return stockList;
    }
}

