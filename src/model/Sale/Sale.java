package model.Sale;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

import model.product.Product;
import ui.Design;




public class Sale {
    private static int count  = 0;
    private final String saleId;
    private ArrayList<SaleItem> items= new ArrayList<>();
    private final BigDecimal total;
    private final String  localDateTime;



    public Sale(ArrayList<SaleItem> items) {
        this.saleId = formatSaleId();
        this.items = items;
        this.total = calculateTotal();
        this.localDateTime = formatDate();
    }

    public String formatDate(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return LocalDateTime.now().format(formatter);
    }

    public BigDecimal calculateTotal(){
        BigDecimal newTotal = new BigDecimal(0);
        for(SaleItem item : items){
            newTotal = newTotal.add(item.getSubTotal());
        }
        return newTotal;
    }
    public String formatSaleId(){
        return  String.format("S-%05d",++count);
    }

    public String getSaleId() {
        return saleId;
    }

    public ArrayList<SaleItem> getProducts() {
        return items;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void displayReceipt(){
        Design.divider();
        System.out.printf("SALE ID: %s\n", saleId);
        Design.divider();
        Design.receiptHeader();
        for(SaleItem item : items){
           System.out.printf("%-20s | %-10.2f | %-10d | %-10.2f\n",item.getProductName(),item.getProductPrice(),item.getQuantity(),item.getSubTotal());
        }
        Design.divider();
        System.out.printf("TOTAL: %.2f\n", total);
        Design.divider();
    }

    public  int getTotalItems(){
        int total = 0;
        for(SaleItem item : items){
            total+=item.getQuantity();
        }
        return total;
    }

    @Override
    public String toString(){
        return  String.format("%-10s | %-10s | %-5d | %-10.2f\n",saleId,localDateTime,getTotalItems(),total);
    }






}
