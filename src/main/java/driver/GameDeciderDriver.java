/*
 * Jonas Corigliano - jbcorigliano@dmacc.edu
 * CIS171 Tues Afternoon
 * Date: 12/7/2026
 * Operating System: Windows 11
 * IDE: IntelliJ IDEA
 * Program Description(short): Gets data from a text file that helps decide what games to play
 * Academic Honesty: I attest that this is my original work.
 * I have not used unauthorized source code, either modified or unmodified
 * Documentation of Resources Used:
 * - https://stackoverflow.com/questions/218155/how-do-i-change-jpanel-inside-a-jframe-on-the-fly
 *   Stack Overflow: How do I change JPanel inside a JFrame on the fly?
 * - https://www.w3schools.com/java/java_fileinputstream.asp
 *   W3 Schools: Java FileInputStream
 * - https://www.w3schools.com/java/java_fileoutputstream.asp
 *   W3 Schools: Java FileOutputStream
 */

package driver;

import model.GameDecider;
import view.GameDeciderView;
import controller.GameDeciderController;

import javax.swing.SwingUtilities;

public class GameDeciderDriver{
    static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable(){
            @Override
            public void run(){
                GameDecider model = new GameDecider();
                GameDeciderView view = new GameDeciderView();
                new GameDeciderController(model, view);
            }
        });
    }
}