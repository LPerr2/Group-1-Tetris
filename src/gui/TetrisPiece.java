package gui;

import java.awt.Color;
import java.io.Serial;
import javax.swing.JPanel;

public class TetrisPiece extends JPanel {
    @Serial
    private static final long serialVersionUID = 5958912779252169944L;

    public TetrisPiece() {
        final int setX = 620;
        final int setY = 50;
        final int width = 260;
        final int height = 200;
        this.setBackground(Color.blue);
        this.setBounds(setX, setY, width, height);
    }
}
