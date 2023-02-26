package view;

import java.awt.Color;
import java.io.Serial;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class TetrisBoard extends JPanel {
    @Serial
    private static final long serialVersionUID = -1013748546840061936L;

    public TetrisBoard() {
        // Avoid magic numbers
        final int setX = 10;
        final int setY = 20;
        final int width = 300;
        final int height = 350;

        this.setBackground(Color.red);
        this.setBounds(setX, setY, width, height);
        final JLabel label = new JLabel("Board Area");
        label.setForeground(Color.white);
        this.add(label);
    }
}
