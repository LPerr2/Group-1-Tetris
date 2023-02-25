package gui;

import java.awt.Color;
import java.io.Serial;
import javax.swing.JPanel;

public class OtherInformation extends JPanel {
    @Serial
    private static final long serialVersionUID = 1205221436623192212L;

    public OtherInformation() {
        final int setX = 620;
        final int setY = 250;
        final int width = 260;
        final int height = 500;
        this.setBackground(Color.green);
        this.setBounds(setX, setY, width, height);
    }
}
