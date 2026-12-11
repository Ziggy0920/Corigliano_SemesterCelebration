// Jonas Corigliano

package view;

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameDeciderView extends JFrame{
    // GUI components
    // Menu GUI
    private JLabel menuLabel0 = new JLabel("|-~=/\\=~- Game Decider -~=/\\=~-|\n");
    private JLabel menuLabel1 = new JLabel("Add games and categories and let\n");
    private JLabel menuLabel2 = new JLabel("the program pick a game for you!\n\n");
    private JLabel menuLabel3 = new JLabel("For all of the indecisive gamers");
    private JButton editListButton = new JButton("Edit Games/Categories");
    private JButton decideButton = new JButton("Make decision");
    // Edit List GUI
    private JLabel gameLabel = new JLabel("Game:");
    private JLabel categoryLabel = new JLabel("Category:");
    private JTextField gameTextbox = new JTextField(10);
    private JTextField categoryTextbox = new JTextField(10);
    private JButton returnToMenuButton = new JButton("Return To Menu");
    private JButton seeListButton = new JButton("See Current Items");
    private JButton addGameButton = new JButton("Add Game");
    private JButton removeGameButton = new JButton("Remove Game");
    private JButton addCategoryButton = new JButton("Add Category");
    private JButton removeCategoryButton = new JButton("Remove Category");
    private JButton addCategoryToGameButton = new JButton("Add Category to Game");
    private JButton removeCategoryFromGameButton = new JButton("Remove Category from Game");
    private JButton togglePriorityButton = new JButton("Toggle Game/Category priority");
    private JLabel errorMessageText = new JLabel(); // will be set to an error message when an invalid input is given
    // "See List" GUI
    private JLabel itemListText = new JLabel(); // will be set to the list of items
    private JButton returnToEditorButton = new JButton("Return to Editor");
    // Decider GUI
    private JLabel suggestionText = new JLabel(); // will be set to Category suggestions
    private JButton yesButton = new JButton("Yes");
    private JButton noButton = new JButton("No");

    // Constructor
    public GameDeciderView(){
        setTitle("Game Decision Maker");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        // Add menu GUI (starting screen)
        add(menuLabel0);
        add(menuLabel1);
        add(menuLabel2);
        add(menuLabel3);
        add(editListButton);
        add(decideButton);

        setSize(300, 200);
        setVisible(true);
    }

    // JTextField input getters for controller
    public String getGameTextboxInput() {return gameTextbox.getText();}
    public String getCategoryTextboxInput() {return categoryTextbox.getText();}

    // setters for controller to change JLabels
    public void returnError(String error){
        errorMessageText.setText("/!\\ ERROR: " + error + " /!\\");
    }
    public void returnItemList(String htmlpList){
        itemListText.setText(htmlpList);
    }
    public void returnCategorySuggestion(String suggestion){
        suggestionText.setText("Are you in the mood to play a " + suggestion + " game?");
    }
    public void returnGameSuggestion(String suggestion){
        suggestionText.setText("Do you want to play " + suggestion + "?");
    }

    // JButton listeners
    // menu
    public void addEditListButton(ActionListener listener){
        editListButton.addActionListener(listener);
    }
    public void addDecideButton(ActionListener listener){
        decideButton.addActionListener(listener);
    }
    // editor
    public void addReturnToMenuButton(ActionListener listener){
        returnToMenuButton.addActionListener(listener);
    }
    public void addSeeListButton(ActionListener listener){
        seeListButton.addActionListener(listener);
    }
    public void addAddGameButton(ActionListener listener){
        addGameButton.addActionListener(listener);
    }
    public void addRemoveGameButton(ActionListener listener){
        removeGameButton.addActionListener(listener);
    }
    public void addAddCategoryButton(ActionListener listener){
        addCategoryButton.addActionListener(listener);
    }
    public void addRemoveCategoryButton(ActionListener listener){
        removeCategoryButton.addActionListener(listener);
    }
    public void addAddCategoryToGameButton(ActionListener listener){
        addCategoryToGameButton.addActionListener(listener);
    }
    public void addRemoveCategoryFromGameButton(ActionListener listener){
        removeCategoryFromGameButton.addActionListener(listener);
    }
    public void addTogglePriorityButton(ActionListener listener){
        togglePriorityButton.addActionListener(listener);
    }
    // see list
    public void addReturnToEditorButton(ActionListener listener){
        returnToEditorButton.addActionListener(listener);
    }
    // decider
    public void addYesButton(ActionListener listener){
        yesButton.addActionListener(listener);
    }
    public void addNoButton(ActionListener listener){
        noButton.addActionListener(listener);
    }
}