package view;

import model.Boardable;

import java.io.Serial;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 * This class represents a custom JMenuBar that contains a File menu with New Game,
 * About, and Exit options. When a user clicks on New Game or About, a dialog box
 * appears with corresponding messages. When a user clicks on Exit, the program exits.
 * @author Harman Singh
 *         Lucas Perry
 *         Windie Le
 *         Shuaib Ali
 * @version Winter 2023
 */
public class MenuBar extends JPanel {
    @Serial
    private static final long serialVersionUID = -8340223118855585654L;
    /** The main JMenuBar. */
    private final JMenuBar myMenu = new JMenuBar();

    /**
     * Constructor for the MenuBar class that sets up the JMenuBar with a File menu
     * and options.
     * Adds action listeners to the New Game, About, and Exit options to show corresponding
     * messages or exit the program.
     */
    public MenuBar(final Boardable theBoard) {
        final JMenu fileMenu;
        fileMenu = new JMenu("File");

        // Avoid String literals by only having one instance of it
        // This is basically the "avoid magic numbers" warning solution for strings
        final String newGame = "New Game";
        final String about = "About";
        final String exit = "Exit";

        final JMenuItem newGameItem = new JMenuItem(newGame);
        final JMenuItem aboutItem = new JMenuItem(about);
        final JMenuItem exitItem = new JMenuItem(exit);

        fileMenu.add(newGameItem);
        fileMenu.add(aboutItem);
        fileMenu.add(exitItem);

        /*newGameItem.addActionListener(e -> JOptionPane.showMessageDialog(
                MenuBar.this, "New Game Started.",
                newGame, JOptionPane.INFORMATION_MESSAGE));*/
        newGameItem.addActionListener(e -> {
            theBoard.newGame();
            JOptionPane.showMessageDialog(this, newGame, newGame, JOptionPane.INFORMATION_MESSAGE);
        });

        aboutItem.addActionListener(e -> JOptionPane.showMessageDialog(
                MenuBar.this,
                """
                        Group: Group 1\s
                        Members: Harman Singh, Lucas Perry, Windie Lee, Shuaib Ali.\s
                        Version: Winter 2023.""",
                about, JOptionPane.INFORMATION_MESSAGE));


        exitItem.addActionListener(e -> System.exit(0));

        myMenu.add(fileMenu);

    }

    /**
     * Getter method for the JMenuBar.
     * @return the JMenuBar myMenu.
     */
    public JMenuBar getMyMenu() {
        return myMenu;
    }
}