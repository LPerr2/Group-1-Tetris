package view;

import java.io.Serial;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class MenuBar extends JPanel {
    @Serial
    private static final long serialVersionUID = -8340223118855585654L;
    /** The main JMenuBar. */
    private final JMenuBar myMenu = new JMenuBar();
    public MenuBar() {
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

        newGameItem.addActionListener(e -> JOptionPane.showMessageDialog(
                MenuBar.this, "New Game Started.",
                newGame, JOptionPane.INFORMATION_MESSAGE));

        aboutItem.addActionListener(e -> JOptionPane.showMessageDialog(
                MenuBar.this,
                """
                        Group: Group 1\s
                        Members: Harman Singh, Lucas Perry, Windie Lee, Shuab Ali.\s
                        Version: Winter 2023.""",
                about, JOptionPane.INFORMATION_MESSAGE));


        exitItem.addActionListener(e -> System.exit(0));

        myMenu.add(fileMenu);

    }

    public JMenuBar getMyMenu() {
        return myMenu;
    }
}
