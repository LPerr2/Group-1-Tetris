package view;

import java.awt.Color;
import java.io.Serial;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Contains the area where the game of Tetris will be played.
 * @author Harman Singh
 *         Lucas Perry
 *         Windie Le
 *         Shuaib Ali
 * @version Winter 2023
 */
public class TetrisBoard extends JPanel {
    @Serial
    private static final long serialVersionUID = -1013748546840061936L;

    /**
     * Creates a blank playing area with a red background.
     */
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
