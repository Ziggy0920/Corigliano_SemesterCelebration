// Jonas Corigliano

package model;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.io.IOException;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class GameDecider {
    ArrayList<Game> games = new ArrayList<Game>();
    ArrayList<Category> categories = new ArrayList<Category>();
    ArrayList<String> suggestions = new ArrayList<String>();
    ArrayList<String> acceptedCategories = new ArrayList<String>();
    ArrayList<String> acceptedGames = new ArrayList<String>();
    boolean hasCategorySuggestion;
    int suggestIdx;

    public String readItemData() throws IOException {
        StringBuilder items = new StringBuilder();
        try(FileInputStream input = new FileInputStream("itemData.txt")){
            int ch;
            while((ch = input.read()) != 1){
                items.append(ch);
            }
            int i = 0;
            int i2;
            while(i < items.length()){
                switch(items.charAt(i)){
                    case '#':
                        i2 = i + 1;
                        i = items.indexOf("\n", i2);
                        categories.add(new Category(items.substring(i2, i)));
                        i++;
                    case '@':
                        i2 = i + 1;
                        i = items.indexOf("\n", i2);
                        games.add(new Game(items.substring(i2, i)));
                        i++;
                    case '&':
                        i2 = i + 1;
                        i = items.indexOf("\n", i2);
                        games.get(games.size() - 1).linkCategory(items.substring(i2, i));
                        i++;
                    default:
                        i++;
                }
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
            for(Category c : categories){
                items.append("#" + c.toString() + "\n");
            }
            for(Game g : games){
                items.append("@" + g.toString() + "\n");
                for(Category c : categories){
                    if(g.hasCategory(c.getCategoryName())){
                        items.append("&" + c.getCategoryName() + "\n");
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

    public boolean hasSuggestion(){
        if(suggestions.isEmpty()){
            return false;
        }
        return true;
    }

    public boolean hasCategorySuggestion(){
        return hasCategorySuggestion;
    }

    public String suggestNext(){
        suggestIdx++;
        return suggestions.get(suggestIdx - 1);
    }

    public void addGame(String title) throws IllegalArgumentException{ // throws exception if parameter is null or empty
        for(Game g : games){
            if(g.getGameTitle().equalsIgnoreCase(title)){ // if the game already exists in the itemData
                throw new IllegalArgumentException("Game " + title + "already exists");
            } else if(title.isEmpty()){
                throw new IllegalArgumentException("Game title must have at least 1 character");
            }
            games.add(new Game(title));
        }
    }

    public void addCategory(String name) throws IllegalArgumentException{ // throws exception if parameter is null or empty
        for(Category c : categories){
            if(c.getCategoryName().equalsIgnoreCase(name)){
                throw new IllegalArgumentException("Category " + name + " already exists");
            } else if(name.isEmpty()){
                throw new IllegalArgumentException("Category name must have at least 1 character");
            }
            categories.add(new Category(name));
        }
    }

    public void removeGame(String title) throws IllegalArgumentException{ // throws exception if parameter is null or empty
        for(int i = 0; i < games.size(); i++){
            if(games.get(i).getGameTitle().equalsIgnoreCase(title)){
                games.remove(i);
                break;
            } else if(title.isEmpty()){
                throw new IllegalArgumentException("Game title must have at least 1 character");
            }
        }
    }

    public void removeCategory(String name) throws IllegalArgumentException{ // throws exception if parameter is null or empty
        for(int i = 0; i < categories.size(); i++){
            if(categories.get(i).getCategoryName().equalsIgnoreCase(name)){
                categories.remove(i);
                for(Game g : games){
                    if(g.hasCategory(name)){
                        g.unlinkCategory(name);
                    }
                }
                break;
            } else if(name.isEmpty()){
                throw new IllegalArgumentException("Category name must have at least 1 character");
            }
        }
    }

    public void addCategoryToGame(String title, String name) throws IllegalArgumentException{ // throws exception if either parameter is null or empty
        if(title.isEmpty() || name.isEmpty()){
            throw new IllegalArgumentException("Both game title and category name must have at least 1 character");
        }
        boolean hasGame = false;
        boolean hasCategory = false;
        for(Game g : games){
            if(g.getGameTitle().equalsIgnoreCase(title)){
                hasGame = true;
            }
        }
        if(!hasGame){
            throw new IllegalArgumentException("Game with title " + title + " does not exist");
        }
        for(Category c : categories){
            if(c.getCategoryName().equalsIgnoreCase(name)){
                hasCategory = true;
            }
        }
        if(!hasCategory){
            throw new IllegalArgumentException("Category with name " + name + "does not exist");
        }

        for(Game g : games){
            if(g.getGameTitle().equalsIgnoreCase(title)){
                g.linkCategory(name);
                break;
            }
        }
    }

    public void removeCategoryFromGame(String title, String name) throws IllegalArgumentException{ // throws exception if either parameter is null or empty
        if(title.isEmpty() || name.isEmpty()){
            throw new IllegalArgumentException("Both game title and category name must have at least 1 character");
        }
        boolean hasGame = false;
        boolean hasCategory = false;
        for(Game g : games){
            if(g.getGameTitle().equalsIgnoreCase(title)){
                hasGame = true;
            }
        }
        if(!hasGame){
            throw new IllegalArgumentException("Game with title " + title + " does not exist");
        }
        for(Category c : categories){
            if(c.getCategoryName().equalsIgnoreCase(name)){
                hasCategory = true;
            }
        }
        if(!hasCategory){
            throw new IllegalArgumentException("Category with name " + name + " does not exist");
        }
        hasCategory = false;
        for(Game g : games){
            if(g.hasCategory(name)){
                hasCategory = true;
            }
        }
        if(!hasCategory){
            throw new IllegalArgumentException("Game with title " + title + " is not linked to category with name " + name);
        }

        for(Game g : games){
            if(g.getGameTitle().equalsIgnoreCase(title)){
                g.unlinkCategory(name);
                break;
            }
        }
    }

    public void curateSuggestions(boolean categoryFill){
        suggestIdx = 0;
        if(categoryFill){
            hasCategorySuggestion = true;
            for(Category c : categories){
                suggestions.add(c.getCategoryName());
            }
        } else{
            hasCategorySuggestion = false;
            for(Game g : games){
                boolean addGame = true;
                for(String c : acceptedCategories){
                    if(!g.hasCategory(c)){
                        if(categories.contains(new Category(c))){
                            break;
                        } else{
                            addGame = false;
                        }
                    }
                }
                if(addGame){
                    suggestions.add(g.getGameTitle());
                }
            }
        }
    }

    public String accept(){
        if(suggestions.isEmpty() && hasCategorySuggestion){
            curateSuggestions(false);
        }
        if(hasCategorySuggestion){
            acceptedCategories.add(suggestions.get(suggestIdx));
        } else{
            return suggestions.get(suggestIdx);
        }
        return "";
    }

    public void reject(){
        if(suggestions.isEmpty() && hasCategorySuggestion){
            curateSuggestions(false);
        }
        suggestions.remove(suggestIdx);
        suggestIdx--;
    }

    public String getItems() throws IOException{
        StringBuilder items = new StringBuilder();
        try{
            String raw = readItemData();
            if(raw.isEmpty()){
                items.append("No items currently saved");
            } else{
                items.append("<html>Categories:<br>");
                int i = 0;
                int i2;
                while(raw.charAt(i) != '@'){
                    i2 = i + 1;
                    i = raw.indexOf("\n", i2);
                    items.append(raw.substring(i2, i) + "<br>");
                    i++;
                }
                items.append("Games:<br>");
                while(i < raw.length()){
                    i2 = i + 1;
                    if(raw.charAt(i) == '&'){
                        items.append("- ");
                    }
                    i = raw.indexOf("\n", i2);
                    items.append(raw.substring(i2, i) + "<br>");
                    i++;
                }
                items.delete(items.length() - 5, items.length());
                items.append("</html>");
            }
            return items.toString();
        } catch(IOException e){
            System.out.println(e.getMessage());
            throw new IOException("itemData.txt read failure on getItems()");
        }
    }
}