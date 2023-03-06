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
    /**
     * Stores text for the new game menu option.
     */
    private static final String NEW_GAME = "New Game";
    /**
     * Stores text for the about menu option.
     */
    private static final String ABOUT = "About";

    /**
     * Stores text for the exit menu option.
     */
    private static final String EXIT = "Exit";

    /**
     * Stores the About info of the group.
     */
    private static final String ABOUT_INFO = """
                        Group: Group 1\s
                        Members: Harman Singh, Lucas Perry, Windie Lee, Shuaib Ali.\s
                        Version: Winter 2023.""";

    /** The main JMenuBar. */
    private final JMenuBar myMenu = new JMenuBar();

    /** JMenu item for the New Game option. */
    private final JMenuItem myNewGameItem = new JMenuItem(NEW_GAME);

    /** JMenu item for the About option.*/
    private final JMenuItem myAboutItem = new JMenuItem(ABOUT);

    /** JMenu item for the Exit option. */
    private final JMenuItem myExitItem = new JMenuItem(EXIT);

    /** Menu menu for the file sub-menu. */
    private final JMenu myFileMenu = new JMenu("File");

    /**
     * Constructor for the MenuBar class that sets up the JMenuBar with a File menu
     * and options.
     * Adds action listeners to the New Game, About, and Exit options to show corresponding
     * messages or exit the program.
     */
    public MenuBar(final Boardable theBoard) {
        super();

        addItemsToMenu();

        addActionListeners(theBoard);

        myMenu.add(myFileMenu);

    }

    /**
     * Adds all the items to the file sub-menu.
     */
    private void addItemsToMenu() {
        myFileMenu.add(myNewGameItem);
        myFileMenu.add(myAboutItem);
        myFileMenu.add(myExitItem);
    }

    /**
     * Adds ActionListeners to the items under file sub-menu.
     */
    private void addActionListeners(final Boardable theBoard) {
        myNewGameItem.addActionListener(e -> {
            theBoard.newGame();
            JOptionPane.showMessageDialog(this, NEW_GAME,
                    NEW_GAME, JOptionPane.INFORMATION_MESSAGE);
        });

        myAboutItem.addActionListener(e -> JOptionPane.showMessageDialog(
                MenuBar.this, ABOUT_INFO,
                /*Title of popup window      ^Info in the window*/
                ABOUT, JOptionPane.INFORMATION_MESSAGE));


        myExitItem.addActionListener(e -> System.exit(0));
    }

    /**
     * Getter method for the JMenuBar.
     * @return the JMenuBar myMenu.
     */
    public JMenuBar getMyMenu() {
        return myMenu;
    }
}