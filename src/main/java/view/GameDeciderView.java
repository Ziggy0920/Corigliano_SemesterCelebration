// Jonas Corigliano

package view;

import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.FlowLayout;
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
    private JLabel itemListText = new JLabel(); // will be set with a function when needed
    private JButton returnToEditorButton = new JButton("Return to Editor");
    // Decider GUI
    private JLabel suggestionText = new JLabel(); // will be set when needed
    private JLabel suggestedItemText = new JLabel(); // will be set when needed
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

    //TODO:
    //  - Add getters for controller to read textbox inputs
    //  - Add setters to get the right data on screen (Suggestions and item list)
    //  - Add listeners to buttons (after adding them in the controller first)
}