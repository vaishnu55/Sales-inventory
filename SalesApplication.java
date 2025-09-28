package com.wipro.sales.main;
import com.wipro.sales.bean.Product;
import com.wipro.sales.bean.Sales;
import com.wipro.sales.bean.SalesReport;
import com.wipro.sales.service.Administrator;
import java.util.*;


public class SalesApplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Administrator admin = new Administrator();

        while (true) {
            System.out.println("\n--- Sales Menu ---");
            System.out.println("1. Insert Stock");
            System.out.println("2. Delete Stock");
            System.out.println("3. Insert Sales");
            System.out.println("4. View Sales Report");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    Product p = new Product();
                    System.out.print("Enter product name: ");
                    p.setProductName(sc.next());
                    System.out.print("Enter quantity: ");
                    p.setQuantityOnHand(sc.nextInt());
                    System.out.print("Enter price: ");
                    p.setProductUnitPrice(sc.nextDouble());
                    System.out.print("Enter reorder level: ");
                    p.setReorderLevel(sc.nextInt());
                    System.out.println(admin.insertStock(p));
                    break;

                case 2:
                    System.out.print("Enter product ID to delete: ");
                    String pid = sc.next();
                    System.out.println(admin.deleteStock(pid));
                    break;

                case 3:
                    Sales s = new Sales();
                    System.out.print("Enter product ID for sale: ");
                    s.setProductID(sc.next());
                    System.out.print("Enter quantity sold: ");
                    s.setQuantitySold(sc.nextInt());
                    System.out.print("Enter sales price per unit: ");
                    s.setSalesPricePerUnit(sc.nextDouble());
                    s.setSalesDate(new java.util.Date());
                    System.out.println(admin.insertSales(s));
                    break;

                case 4:
                    ArrayList<SalesReport> report = admin.getSalesReport();
                    for (SalesReport sr : report) {
                        System.out.println(sr.getSalesID() + " " + sr.getProductName() +
                                           " Qty:" + sr.getQuantitySold() +
                                           " Profit:" + sr.getProfitAmount());
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);
            }
        }
    }
}
