package repository;

import model.product.Category;
import model.product.Product;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

public class ProductRepository {
    private final HashMap<String, Product> products = new HashMap<>();
    private final HashMap<String, Category> categories = new HashMap<>();


    public void addProduct(Product product){
        products.put(product.getProductId(),product);
    }
    public void addCategory(Category category){
        categories.put(category.getCategoryId(),category);
    }

    public Collection<Category> getCategories() {
        return categories.values();
    }

    public Collection<Product> getProducts() {
        return products.values();
    }

    public ArrayList<Product> findProduct(String name){
        ArrayList<Product> findProducts = new ArrayList<>();
        for(Product product: products.values()){
            if(product.getProductName().contentEquals(name)){
             findProducts.add(product);
            }
        }
        return findProducts;

    }

}
