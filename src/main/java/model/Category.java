// Jonas Corigliano

package model;

public class Category {
    // fields
    private String categoryName;

    //constructor
    public Category(String name){
        setCategoryName(name);
    }

    //getters/setters
    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
}