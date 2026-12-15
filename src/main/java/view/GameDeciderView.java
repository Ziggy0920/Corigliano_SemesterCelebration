// Jonas Corigliano

package view;

import javax.swing.*;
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
        goToMenu();
    }

    // JTextField input getters for controller
    public String getGameTextboxInput() {return gameTextbox.getText();}
    public String getCategoryTextboxInput() {return categoryTextbox.getText();}

    // setters for controller to change JLabels
    public void giveCategorySuggestion(String suggestion){
        suggestionText.setText("Are you in the mood to play a " + suggestion + " game?");
    }
    public void giveGameSuggestion(String suggestion){
        suggestionText.setText("Do you want to play " + suggestion + "?");
    }
    public void noGames(){
        touchGrass();
        suggestionText.setText("There are no games to suggest. Try adding some!");
    }
    public void touchGrass(){
        getContentPane().removeAll();
        getContentPane().add(new JPanel());
        setVisible(false);
        add(suggestionText);
        add(returnToMenuButton);
        suggestionText.setText("It appears you are not in the mood to play a game right now. Try touching some grass!");
        setSize(525, 125);
        setVisible(true);
    }
    // screen changing
    public void goToMenu(){
        getContentPane().removeAll();
        getContentPane().add(new JPanel());
        setVisible(false);
        add(menuLabel0);
        add(menuLabel1);
        add(menuLabel2);
        add(menuLabel3);
        add(editListButton);
        add(decideButton);
        setSize(300, 200);
        setVisible(true);
    }
    public void goToEditor(){
        getContentPane().removeAll();
        getContentPane().add(new JPanel());
        setVisible(false);
        add(gameLabel);
        add(gameTextbox);
        add(categoryLabel);
        add(categoryTextbox);
        add(returnToMenuButton);
        add(seeListButton);
        add(addGameButton);
        add(removeGameButton);
        add(addCategoryButton);
        add(removeCategoryButton);
        add(addCategoryToGameButton);
        add(removeCategoryFromGameButton);
        setSize(500, 300);
        setVisible(true);
    }
    public void goToSeeList(String list){
        getContentPane().removeAll();
        getContentPane().add(new JPanel());
        setVisible(false);
        add(itemListText);
        add(returnToEditorButton);
        itemListText.setText(list);
        setSize(500, 800);
        setVisible(true);
    }
    public void goToDecide(){
        getContentPane().removeAll();
        getContentPane().add(new JPanel());
        setVisible(false);
        add(suggestionText);
        add(yesButton);
        add(noButton);
        setSize(800, 150);
        setVisible(true);
    }
    public void goToAccept(String title){
        getContentPane().removeAll();
        getContentPane().add(new JPanel());
        setVisible(false);
        add(suggestionText);
        add(returnToMenuButton);
        suggestionText.setText("You have chosen " + title + "! You may go play now");
        setSize(800, 150);
        setVisible(true);
    }
    public void goToError(String message){
        getContentPane().removeAll();
        getContentPane().add(new JPanel());
        setVisible(false);
        add(errorMessageText);
        add(returnToMenuButton);
        errorMessageText.setText(message);
        setSize(1000, 100);
        setVisible(true);
    }

    // JButton listeners
    // menu
    public void addEditListListener(ActionListener listener){
        editListButton.addActionListener(listener);
    }
    public void addDecideListener(ActionListener listener){
        decideButton.addActionListener(listener);
    }
    // editor
    public void addReturnToMenuListener(ActionListener listener){
        returnToMenuButton.addActionListener(listener);
    }
    public void addSeeListListener(ActionListener listener){
        seeListButton.addActionListener(listener);
    }
    public void addAddGameListener(ActionListener listener){
        addGameButton.addActionListener(listener);
    }
    public void addRemoveGameListener(ActionListener listener){
        removeGameButton.addActionListener(listener);
    }
    public void addAddCategoryListener(ActionListener listener){
        addCategoryButton.addActionListener(listener);
    }
    public void addRemoveCategoryListener(ActionListener listener){
        removeCategoryButton.addActionListener(listener);
    }
    public void addAddCategoryToGameListener(ActionListener listener){
        addCategoryToGameButton.addActionListener(listener);
    }
    public void addRemoveCategoryFromGameListener(ActionListener listener){
        removeCategoryFromGameButton.addActionListener(listener);
    }
    // see list
    public void addReturnToEditorListener(ActionListener listener){
        returnToEditorButton.addActionListener(listener);
    }
    // decider
    public void addYesListener(ActionListener listener){
        yesButton.addActionListener(listener);
    }
    public void addNoListener(ActionListener listener){
        noButton.addActionListener(listener);
    }
}