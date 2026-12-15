// Jonas Corigliano

package model;

import java.util.ArrayList;

public class Game {
    //fields
    private String gameTitle;
    private ArrayList<String> categories = new ArrayList<String>();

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
        if(categories.isEmpty()){
            return false;
        }
        for(String c : categories){
            if(name.equals(c)){
                return true;
            }
        }
        return false;
    }

    public boolean isLinked(){
        if(categories.isEmpty()){
            return false;
        }
        return true;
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