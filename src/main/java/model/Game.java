// Jonas Corigliano

package model;

import java.util.ArrayList;

public class Game {
    //fields
    private String gameTitle;
    private boolean hasPriority;
    private ArrayList<String> categories;

    //constructor
    public Game(String title){
        setGameTitle(title);
        this.hasPriority = false;
    }
    public Game(String title, boolean priority){
        setGameTitle(title);
        this.hasPriority = priority;
    }

    //getters/setters
    public String getGameTitle() {
        return gameTitle;
    }

    public void setGameTitle(String gameTitle) {
        this.gameTitle = gameTitle;
    }

    public boolean checkPriority() {
        return hasPriority;
    }

    public void togglePriority() {
        this.hasPriority = !this.hasPriority;
    }

    public ArrayList<String> getCategories() {
        return categories;
    }

    public boolean hasCategory(String name){
        for(String c : categories){
            if(name.equals(c)){
                return true;
            }
        }
        return false;
    }

    public void linkCategory(String name) {
        if(!this.categories.contains(name)){
            this.categories.add(name);
        }
    }

    public void unlinkCategory(String name) {
        if(this.categories.contains(name)){
            this.categories.remove(name);
        }
    }
    // toString
    public String toString(){
        StringBuilder sb = new StringBuilder(getGameTitle());
        if(checkPriority()){
            sb.append(">");
        } else{
            sb.append("<");
        }
        return sb.toString();
    }
}