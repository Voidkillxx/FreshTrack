package model.product;

public class Category {
    private static int count = 0;
    private final String categoryId;
    private String categoryName;

    public  Category(String name){
        this.categoryName = name;
        categoryId = formatCategoryId();
    }

    public Category(String name, String categoryId){
        this.categoryName = name;
        this.categoryId = categoryId;
    }

    private String formatCategoryId(){
        return String.format("CAT-%03d",++count);
    }

    public void setCount(int newCount){
        count = newCount;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public String getCategoryId(){
        return categoryId;
    }

}
