package ui;

import model.product.SaleItem;

public class Design {

    public static void divider(){
        System.out.println("==================================================================");
    }

    public static void receiptHeader(){
        Design.divider();
        System.out.printf("%-20s | %-10s | %-10s | %-10s\n",
               "Product","Price","Quantity","subTotal");
        Design.divider();
    }

}
