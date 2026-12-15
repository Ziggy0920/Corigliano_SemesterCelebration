// Jonas Corigliano

package model;

import java.util.ArrayList;

public class Game {
    //fields
    private String gameTitle;
    private ArrayList<String> categories;

    //constructor
    public Game(String title){
        setGameTitle(title);
    }

    //getters/setters
    public String getGameTitle() {
        return gameTitle;
    }

    public void setGameTitle(String gameTitle) {
        this.gameTitle = gameTitle;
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
}