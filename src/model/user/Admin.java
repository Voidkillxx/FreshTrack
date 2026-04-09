package model.user;

public class Admin extends User {
    private static int count = 0;
    private String adminId;

    public Admin( String name, String password, String username) {
        super( name, password, username);
    }

    public void viewCashierSale(Cashier cashier){
        cashier.displaySales();
    }

}
