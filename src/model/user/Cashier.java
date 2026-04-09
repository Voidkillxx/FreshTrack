package model.user;

import model.Sale.Sale;

import java.util.HashMap;

public class Cashier extends  User{
    private static int count  = 0;
    private String cashierId ;
    private HashMap<String, Sale> cashierSales =  new HashMap<>();
    public Cashier( String name, String password, String username) {
        super( name, password, username);
        cashierId = formatCashierId();
    }

    String formatCashierId(){
        return String.format("CH-%03d",++count);
    }

    public void addSale(Sale sale){
        cashierSales.put(sale.getSaleId(),sale);
    }

    public void displaySales(){

    }



}
