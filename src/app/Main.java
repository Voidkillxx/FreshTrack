package app;

import model.product.Category;
import model.product.Product;
import model.Sale.Sale;
import model.product.SaleItem;

import java.math.BigDecimal;
import java.util.ArrayList;

class Main{

    public static void main(String[]args){
        // --- Categories ---
        Category cat1 = new Category("Fruits");
        Category cat2 = new Category("Vegetables");
        Category cat3 = new Category("Dairy");
        Category cat4 = new Category("Meat");
        Category cat5 = new Category("Beverages");

// --- Products (Standardized with Cost and Price) ---
        Product p1 = new Product("Fuji Apple", cat1, new BigDecimal("15.00"), new BigDecimal("25.50"), 50);
        Product p2 = new Product("Carrot Bag", cat2, new BigDecimal("30.00"), new BigDecimal("45.00"), 3); // Low Stock! [cite: 12]
        Product p3 = new Product("Fresh Milk", cat3, new BigDecimal("75.00"), new BigDecimal("95.00"), 12);
        Product p4 = new Product("Chicken Breast", cat4, new BigDecimal("180.00"), new BigDecimal("230.00"), 8);
        Product p5 = new Product("Bottled Water", cat5, new BigDecimal("8.00"), new BigDecimal("15.00"), 100);

// --- Sale #1: Multi-item Purchase ---
        String sId1 = "SAL-00001";
        ArrayList<SaleItem> items1 = new ArrayList<>();
        items1.add(new SaleItem(sId1, p1, 2)); // Total for item: 51.00
        items1.add(new SaleItem(sId1, p3, 1)); // Total for item: 95.00
        Sale sale1 = new Sale(items1);        // Total for sale: 146.00

// --- Sale #2: Bulk Water ---
        String sId2 = "SAL-00002";
        ArrayList<SaleItem> items2 = new ArrayList<>();
        items2.add(new SaleItem(sId2, p5, 10)); // Total for item: 150.00
        Sale sale2 = new Sale(items2);         // Total for sale: 150.00
        sale1.displayReceipt();
       System.out.println(sale2);


    }

}