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

    // inner classes
    // FIXME: add all classes for all listeners
}
