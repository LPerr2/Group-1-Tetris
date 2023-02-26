package gui;

import javax.swing.*;
import java.awt.*;

public class TetrisBoard extends JPanel {
    public TetrisBoard(){
        this.setBackground(Color.red);
        this.setBounds(10, 20,300,350);
        JLabel label = new JLabel("Board Area");
        this.add(label);
    }
}
