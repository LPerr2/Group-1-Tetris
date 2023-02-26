package gui;

import javax.swing.*;
import java.awt.*;

public class TetrisPiece extends JPanel {
    public TetrisPiece(){
        this.setBackground(Color.blue);
        this.setBounds(310,20,130,100);
        JLabel label = new JLabel("Info Area");
        this.add(label);
    }
}
