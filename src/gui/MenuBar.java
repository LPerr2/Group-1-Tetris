package gui;

import javax.swing.*;
import java.awt.event.KeyEvent;

public class MenuBar {
    private JMenuBar menu = new JMenuBar();
    public MenuBar(){

        JMenu fileMenu = new JMenu("File");
        JMenu aboutMenu = new JMenu("About");
        JMenu helpMenu = new JMenu("Help");
        JMenu exitMenu = new JMenu("Exit");

        fileMenu.setMnemonic(KeyEvent.VK_F);
        aboutMenu.setMnemonic(KeyEvent.VK_A);
        helpMenu.setMnemonic(KeyEvent.VK_H);
        exitMenu.setMnemonic(KeyEvent.VK_E);

        menu.add(fileMenu);
        menu.add(aboutMenu);
        menu.add(helpMenu);
        menu.add(exitMenu);
    }

    public JMenuBar getMenu() {
        return menu;
    }
}
