package gui;

import java.awt.Color;
import java.io.Serial;
import javax.swing.JPanel;

public class TetrisBoard extends JPanel {
    @Serial
    private static final long serialVersionUID = -1013748546840061936L;

    public TetrisBoard() {
        final int setX = 20;
        final int setY = 50;
        final int width = 600;
        final int height = 700;
        this.setBackground(Color.red);
        this.setBounds(setX, setY, width, height);
    }
}
