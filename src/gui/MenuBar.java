package gui;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MenuBar extends JPanel {
    private JMenuBar myMenu = new JMenuBar();
    private JMenu myFileMenu;
    public MenuBar(){

        myFileMenu = new JMenu("File");

        JMenuItem newGameItem = new JMenuItem("New Game");
        JMenuItem aboutItem = new JMenuItem("About");
        JMenuItem exitItem = new JMenuItem("Exit");

        myFileMenu.add(newGameItem);
        myFileMenu.add(aboutItem);
        myFileMenu.add(exitItem);

        newGameItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(MenuBar.this,"New Game Started.","New Game",JOptionPane.INFORMATION_MESSAGE);
            }
        });

        aboutItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(MenuBar.this,"Group: Group 1 \nMembers: Harman Singh, Lucas Perry, Windie Lee, Shuab Ali. \nVersion: Winter 2023.","About",JOptionPane.INFORMATION_MESSAGE);
            }
        });


        exitItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        myMenu.add(myFileMenu);

    }

    public JMenuBar getMyMenu() {
        return myMenu;
    }
}
