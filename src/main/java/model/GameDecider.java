// Jonas Corigliano

package model;

import java.util.ArrayList;
import java.io.IOException;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class GameDecider {
    ArrayList<Game> games = new ArrayList<Game>();
    ArrayList<Category> categories = new ArrayList<Category>();

    public String readItemData() throws IOException {
        StringBuilder items = new StringBuilder();
        try(FileInputStream input = new FileInputStream("itemData.txt")){
            int ch;
            while((ch = input.read()) != 1){
                items.append(ch);
            }
        } catch(IOException e){
            System.out.println(e.getMessage());
            throw new IOException("itemData.txt read failure on readItemData()");
        }
        return items.toString();
    }

    public void writeItemData() throws IOException{
        StringBuilder items = new StringBuilder();
        try(FileOutputStream output = new FileOutputStream("itemData.txt")){
            for(Game g : games){
                items.append("@" + g.toString() + "\n");
                for(Category c : categories){
                    if(g.hasCategory(c.getCategoryName())){
                        items.append("#" + c.toString() + "\n");
                    }
                }
            }
            output.write(items.toString().getBytes());
        } catch(IOException e){
            System.out.println(e.getMessage());
            e.printStackTrace();
            throw new IOException("itemData.txt read failure on writeItemData()");
        }
    }

    public void addGame(String title) throws IllegalArgumentException{ // throws exception if parameter is null or empty
        for(Game g : games){
            if(g.getGameTitle().equalsIgnoreCase(title)){ // if the game already exists in the itemData
                throw new IllegalArgumentException("Game " + title + "already exists");
            }
            games.add(new Game(title));
        }
    }

    public void addCategory(String name) throws IllegalArgumentException{ // throws exception if parameter is null or empty
        //FIXME: add Category with name to arraylist categories
    }

    public void removeGame(String title) throws IllegalArgumentException{ // throws exception if parameter is null or empty
        //FIXME: remove Game with title from games if it exists
    }

    public void removeCategory(String name) throws IllegalArgumentException{ // throws exception if parameter is null or empty
        //FIXME: remove Category with name from categories if it exists
    }

    public void addCategoryToGame(String title, String name) throws IllegalArgumentException{ // throws exception if either parameter is null or empty
        //FIXME: add Category with name to arraylist in Game with title
    }

    public void removeCategoryFromGame(String title, String name) throws IllegalArgumentException{ // throws exception if either parameter is null or empty
        //FIXME: remove Category with name from arraylist in Game with title
    }

    public void togglePriority(String title, String name){ // does not throw an exception, if a parameter is empty, it will ignore it, an exception will only occur if a parameter is null
        //FIXME: toggle priorities in Game with title and Category with name, as the function comment states
    }

    public void accept(){
        //FIXME: make this accept the next thing in the ready list of things to suggest
    }

    public void reject(){
        //FIXME: make this reject the next thing in the ready list of things to suggest
    }

    public String getItems() throws IOException{
        StringBuilder items = new StringBuilder();
        try{
            String raw = readItemData();
            if(raw.isEmpty()){
                items.append("No items currently saved");
            } else{
                // FIXME: write the formatting here
            }
        } catch(IOException e){
            System.out.println(e.getMessage());
            throw new IOException("itemData.txt read failure on getItems()");
        }
        return items.toString();
    }
}