// Jonas Corigliano

package model;

public class Category {
    // fields
    private String categoryName;
    private boolean hasPriority;

    //constructor
    public Category(String name){
        setCategoryName(name);
        this.hasPriority = false;
    }

    //getters/setters
    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public boolean checkPriority() {
        return hasPriority;
    }

    public void togglePriority() {
        this.hasPriority = !this.hasPriority;
    }
    // toString
    public String toString(){
        StringBuilder sb = new StringBuilder(getCategoryName() + " : ");
        if(checkPriority()){
            sb.append("Has Priority");
        } else{
            sb.append("No Priority");
        }
        return sb.toString();
    }
}