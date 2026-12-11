// Jonas Corigiano

package controller;

import model.GameDecider;
import view.GameDeciderView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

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
        // FIXME: add all needed listeners here
    }

    // inner listener classes
    // FIXME: add all classes for all listeners
    public class EditListListener implements ActionListener{
        private GameDecider model;
        private GameDeciderView view;

        public EditListListener(GameDecider model, GameDeciderView view){
            this.model = model;
            this.view = view;
        }

        @Override
        public void actionPerformed(ActionEvent e){
            // FIXME: make this change the view to the edit list screen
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
            // FIXME: make this change the view to the edit list screen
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
            // FIXME: make this change the view to the edit list screen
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
            // FIXME: make this change the view to the edit list screen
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
            // FIXME: make this change the view to the edit list screen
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
            // FIXME: make this change the view to the edit list screen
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
            // FIXME: make this change the view to the edit list screen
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
            // FIXME: make this change the view to the edit list screen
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
            // FIXME: make this change the view to the edit list screen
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
            // FIXME: make this change the view to the edit list screen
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
            // FIXME: make this change the view to the edit list screen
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
            // FIXME: make this change the view to the edit list screen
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
            // FIXME: make this change the view to the edit list screen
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
            // FIXME: make this change the view to the edit list screen
        }
    }
}
