// Jonas Corigiano

package controller;

import model.GameDecider;
import view.GameDeciderView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;

public class GameDeciderController {
    // fields
    private GameDecider model;
    private GameDeciderView view;

    // constructors
    public GameDeciderController(GameDecider model, GameDeciderView view){
        this.model = model;
        this.view = view;
        initListeners();
    }

    // helper methods
    private void initListeners(){
        EditListListener editListListener = new EditListListener(model, view);
        DecideListener decideListener = new DecideListener(model, view);
        ReturnToMenuListener returnToMenuListener = new ReturnToMenuListener(model, view);
        SeeListListener seeListListener = new SeeListListener(model, view);
        AddGameListener addGameListener = new AddGameListener(model, view);
        RemoveGameListener removeGameListener = new RemoveGameListener(model, view);
        AddCategoryListener addCategoryListener = new AddCategoryListener(model, view);
        RemoveCategoryListener removeCategoryListener = new RemoveCategoryListener(model, view);
        AddCategoryToGameListener addCategoryToGameListener = new AddCategoryToGameListener(model, view);
        RemoveCategoryFromGameListener removeCategoryFromGameListener = new RemoveCategoryFromGameListener(model, view);
        TogglePriorityListener togglePriorityListener = new TogglePriorityListener(model, view);
        ReturnToEditorListener returnToEditorListener = new ReturnToEditorListener(model, view);
        YesListener yesListener = new YesListener(model, view);
        NoListener noListener = new NoListener(model, view);

        view.addEditListListener(editListListener);
        view.addDecideListener(decideListener);
        view.addReturnToMenuListener(returnToMenuListener);
        view.addSeeListListener(seeListListener);
        view.addAddGameListener(addGameListener);
        view.addRemoveGameListener(removeGameListener);
        view.addAddCategoryListener(addCategoryListener);
        view.addRemoveCategoryListener(removeCategoryListener);
        view.addAddCategoryToGameListener(addCategoryToGameListener);
        view.addRemoveCategoryFromGameListener(removeCategoryFromGameListener);
        view.addTogglePriorityListener(togglePriorityListener);
        view.addReturnToEditorListener(returnToEditorListener);
        view.addYesListener(yesListener);
        view.addNoListener(noListener);
    }

    // inner listener classes
    public class EditListListener implements ActionListener{
        private GameDecider model;
        private GameDeciderView view;

        public EditListListener(GameDecider model, GameDeciderView view){
            this.model = model;
            this.view = view;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            view.goToEditor();
            try {
                model.readItemData();
            } catch(IOException ex){
                System.out.println(ex.getMessage());
                view.goToError("Failed to read data from text file: " + ex.getMessage());
            }
        }
    }
    public class DecideListener implements ActionListener{
        private GameDecider model;
        private GameDeciderView view;

        public DecideListener(GameDecider model, GameDeciderView view){
            this.model = model;
            this.view = view;
        }

        @Override
        public void actionPerformed(ActionEvent e){
            view.goToDecide();
            model.curateSuggestions(true);
            if(model.hasSuggestion()){
                if(model.hasCategorySuggestion()){
                    view.giveCategorySuggestion(model.suggestNext());
                } else{
                    view.giveGameSuggestion(model.suggestNext());
                }
            } else{
                view.touchGrass();
            }
        }
    }

    public class ReturnToMenuListener implements ActionListener{
        private GameDecider model;
        private GameDeciderView view;

        public ReturnToMenuListener(GameDecider model, GameDeciderView view){
            this.model = model;
            this.view = view;
        }

        @Override
        public void actionPerformed(ActionEvent e){
            try {
                model.writeItemData();
            } catch(IOException ex){
                System.out.println(ex.getMessage());
                view.goToError("Error writing formatted data to text file: " + ex.getMessage());
            }
            view.goToMenu();
        }
    }
    public class SeeListListener implements ActionListener{
        private GameDecider model;
        private GameDeciderView view;

        public SeeListListener(GameDecider model, GameDeciderView view){
            this.model = model;
            this.view = view;
        }

        @Override
        public void actionPerformed(ActionEvent e){
            try {
                model.writeItemData();
                view.goToSeeList(model.getItems());
            } catch(IOException ex){
                System.out.println(ex.getMessage());
                view.goToError("Error writing formatted data to text file: " + ex.getMessage());
            }
        }
    }
    public class AddGameListener implements ActionListener{
        private GameDecider model;
        private GameDeciderView view;

        public AddGameListener(GameDecider model, GameDeciderView view){
            this.model = model;
            this.view = view;
        }

        @Override
        public void actionPerformed(ActionEvent e){
            try{
                model.addGame(view.getGameTextboxInput());
            } catch(IllegalArgumentException ex){
                System.out.println(ex.getMessage());
                view.goToError("Could not add game to itemData: " + ex.getMessage());
            }

        }
    }
    public class RemoveGameListener implements ActionListener{
        private GameDecider model;
        private GameDeciderView view;

        public RemoveGameListener(GameDecider model, GameDeciderView view){
            this.model = model;
            this.view = view;
        }

        @Override
        public void actionPerformed(ActionEvent e){
            try {
                model.removeGame(view.getGameTextboxInput());
            } catch(IllegalArgumentException ex){
                System.out.println(ex.getMessage());
                view.goToError("Could not remove game from itemData: " + ex.getMessage());
            }
        }
    }
    public class AddCategoryListener implements ActionListener{
        private GameDecider model;
        private GameDeciderView view;

        public AddCategoryListener(GameDecider model, GameDeciderView view){
            this.model = model;
            this.view = view;
        }

        @Override
        public void actionPerformed(ActionEvent e){
            try {
                model.addCategory(view.getCategoryTextboxInput());
            } catch(IllegalArgumentException ex){
                System.out.println(ex.getMessage());
                view.goToError("Could not add category to itemData: " + ex.getMessage());
            }
        }
    }
    public class RemoveCategoryListener implements ActionListener{
        private GameDecider model;
        private GameDeciderView view;

        public RemoveCategoryListener(GameDecider model, GameDeciderView view){
            this.model = model;
            this.view = view;
        }

        @Override
        public void actionPerformed(ActionEvent e){
            try {
                model.removeCategory(view.getCategoryTextboxInput());
            } catch(IllegalArgumentException ex){
                System.out.println(ex.getMessage());
                view.goToError("Could not remove category from itemData: " + ex.getMessage());
            }
        }
    }
    public class AddCategoryToGameListener implements ActionListener{
        private GameDecider model;
        private GameDeciderView view;

        public AddCategoryToGameListener(GameDecider model, GameDeciderView view){
            this.model = model;
            this.view = view;
        }

        @Override
        public void actionPerformed(ActionEvent e){
            try {
                model.addCategoryToGame(view.getGameTextboxInput(), view.getCategoryTextboxInput());
            } catch(IllegalArgumentException ex){
                System.out.println(ex.getMessage());
                view.goToError("Could not add category to game: " + ex.getMessage());
            }
        }
    }
    public class RemoveCategoryFromGameListener implements ActionListener{
        private GameDecider model;
        private GameDeciderView view;

        public RemoveCategoryFromGameListener(GameDecider model, GameDeciderView view){
            this.model = model;
            this.view = view;
        }

        @Override
        public void actionPerformed(ActionEvent e){
            try {
                model.removeCategoryFromGame(view.getGameTextboxInput(), view.getCategoryTextboxInput());
            } catch(IllegalArgumentException ex){
                System.out.println(ex.getMessage());
                view.goToError("Could not remove category from game: " + ex.getMessage());
            }
        }
    }
    public class TogglePriorityListener implements ActionListener{
        private GameDecider model;
        private GameDeciderView view;

        public TogglePriorityListener(GameDecider model, GameDeciderView view){
            this.model = model;
            this.view = view;
        }

        @Override
        public void actionPerformed(ActionEvent e){
            model.togglePriority(view.getGameTextboxInput(), view.getCategoryTextboxInput());
        }
    }
    public class ReturnToEditorListener implements ActionListener{
        private GameDecider model;
        private GameDeciderView view;

        public ReturnToEditorListener(GameDecider model, GameDeciderView view){
            this.model = model;
            this.view = view;
        }

        @Override
        public void actionPerformed(ActionEvent e){
            try{
                model.readItemData();
            } catch(IOException ex){
                System.out.println(ex.getMessage());
                view.goToError("Failed to read data from text file: " + ex.getMessage());
            }
            view.goToEditor();
        }
    }
    public class YesListener implements ActionListener{
        private GameDecider model;
        private GameDeciderView view;

        public YesListener(GameDecider model, GameDeciderView view){
            this.model = model;
            this.view = view;
        }

        @Override
        public void actionPerformed(ActionEvent e){
            if(model.hasCategorySuggestion()){
                model.accept();
                if(model.hasSuggestion()){
                    if(model.hasCategorySuggestion()){
                        view.giveCategorySuggestion(model.suggestNext());
                    } else{
                        view.giveGameSuggestion(model.suggestNext());
                    }
                } else{
                    view.touchGrass();
                }
            } else{
                view.goToAccept(model.accept());
            }
        }
    }
    public class NoListener implements ActionListener{
        private GameDecider model;
        private GameDeciderView view;

        public NoListener(GameDecider model, GameDeciderView view){
            this.model = model;
            this.view = view;
        }

        @Override
        public void actionPerformed(ActionEvent e){
            model.reject();
            if(model.hasSuggestion()){
                if(model.hasCategorySuggestion()){
                    view.giveCategorySuggestion(model.suggestNext());
                } else{
                    view.giveGameSuggestion(model.suggestNext());
                }
            } else{
                view.touchGrass();
            }
        }
    }
}
