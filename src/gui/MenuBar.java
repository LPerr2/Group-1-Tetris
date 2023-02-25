package gui;

import java.awt.event.KeyEvent;
import javax.swing.JMenu;
import javax.swing.JMenuBar;

public class MenuBar {
    /** The JMenuBar to display the fileMenu, aboutMenu, helpMenu and exitMenu. */
    private final JMenuBar myMenu = new JMenuBar();
    public MenuBar() {
        final JMenu fileMenu = new JMenu("File");
        final JMenu aboutMenu = new JMenu("About");
        final JMenu helpMenu = new JMenu("Help");
        final JMenu exitMenu = new JMenu("Exit");

        fileMenu.setMnemonic(KeyEvent.VK_F);
        aboutMenu.setMnemonic(KeyEvent.VK_A);
        helpMenu.setMnemonic(KeyEvent.VK_H);
        exitMenu.setMnemonic(KeyEvent.VK_E);

        myMenu.add(fileMenu);
        myMenu.add(aboutMenu);
        myMenu.add(helpMenu);
        myMenu.add(exitMenu);
    }

    public JMenuBar getMenu() {
        return myMenu;
    }
}
