package model.product;

import java.math.BigDecimal;

public class Product {
    private static int count = 0;
    private String productId;
    private Category category;
    private BigDecimal price;
    private BigDecimal cost;
    private boolean isAvailable;
    private int quantity;
    private String productName;

    public Product(String productName,Category category,BigDecimal price,BigDecimal cost, int quantity){
        this.price = price;
        this.category = category;
        this.productName = productName;
        this.quantity = quantity;
        this.productId = formatProductId();
        this.cost = cost;
        this.isAvailable  = quantity > 0;


    }

    public Product(String productName,Category category,BigDecimal price, int quantity,String productId){
        this.price = price;
        this.category = category;
        this.productName = productName;
        this.quantity = quantity;
        this.productId = productId;
    }

    private String formatProductId(){
        return String.format("PROD-%05d",++count);
    }


    public String getProductId() {
        return productId;
    }

    public Category getCategory() {
        return category;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable() {
        isAvailable = true;
    }
    public void notAvailable() {
        isAvailable = false;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setCount(int newCount){
        count  = newCount;
    }

    public void displayProductDetails(){
        System.out.printf("%-10s  | %-20s | %-30s | %-10.2f | %-10.2f | %-10d | %10s\n",
                productId,category.getCategoryName(),productName,cost,price,quantity,isAvailable ? "Available" : "Not Available");
    }

    public BigDecimal getCost() {
        return cost;
    }
}
