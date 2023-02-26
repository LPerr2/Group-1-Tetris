package gui;

import javax.swing.*;
import java.awt.*;

public class OtherInformation extends JPanel {
    public OtherInformation(){
        this.setBackground(Color.green);
        this.setBounds(310,120,130,250);
        JLabel label = new JLabel("Info Area");
        this.add(label);
    }
}
