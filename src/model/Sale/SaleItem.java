package model.Sale;

import model.product.Product;

import java.math.BigDecimal;

public class SaleItem {
     private final String salesId;
     private final Product product;
     private final int quantity;
     private final BigDecimal totalItemPrice;

        public SaleItem(String salesId, Product product, int quantity) {
            this.salesId = salesId;
            this.product = product;
            this.quantity = quantity;
            this.totalItemPrice = calculateTotalPrice();
        }

        private BigDecimal calculateTotalPrice(){
            return getProductPrice().multiply(BigDecimal.valueOf(quantity));
        }

        public String getSalesId() {
            return salesId;
        }

        public Product getProduct() {
            return product;
        }

        public String getProductName(){
            return product.getProductName();
        }

        public BigDecimal getProductPrice(){
            return product.getPrice();
        }

        public int getQuantity() {
            return quantity;
        }

        public BigDecimal getSubTotal() {
            return totalItemPrice;
        }


}
