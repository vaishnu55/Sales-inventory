package com.wipro.sales.service;

import java.util.*;
import com.wipro.sales.bean.*;
import com.wipro.sales.dao.*;

public class Administrator {
    private StockDao stockDao = new StockDao();
    private SalesDao salesDao = new SalesDao();

    public String insertStock(Product p) {
        if (p == null || p.getProductName().length() < 2) {
            return "Data not valid for insertion";
        }
        String id = stockDao.generateProductID(p.getProductName());
        p.setProductID(id);
        stockDao.insertStock(p);
        return id;
    }

    public String deleteStock(String productID) {
        return stockDao.deleteStock(productID) ? "deleted" : "record cannot be deleted";
    }

    public String insertSales(Sales s) {
        if (s == null) return "Object not valid for insertion";
        Product prod = stockDao.getStock(s.getProductID());
        if (prod == null) return "Unknown product for sales";
        if (prod.getQuantityOnHand() < s.getQuantitySold()) return "Not enough stock on hand for sales";
        if (s.getSalesDate().after(new java.util.Date())) return "Invalid date";

        String sid = salesDao.generateSalesID(s.getSalesDate());
        s.setSalesID(sid);
        salesDao.insertSales(s);
        stockDao.updateStock(prod.getProductID(), s.getQuantitySold());
        return "Sales Completed";
    }

    public ArrayList<SalesReport> getSalesReport() {
        return salesDao.getSalesReport(stockDao.getAllStock());
    }
}
