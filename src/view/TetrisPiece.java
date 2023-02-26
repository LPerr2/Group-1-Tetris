package view;

import java.awt.Color;
import java.io.Serial;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Contains the next tetris piece.
 * @author Harman Singh
 *         Lucas Perry
 *         Windie Le
 *         Shuaib Ali
 * @version Winter 2023
 */
public class TetrisPiece extends JPanel {
    @Serial
    private static final long serialVersionUID = 5958912779252169944L;

    /**
     * JPanel that contains the next tetris piece.
     */
    public TetrisPiece() {
        // Avoid magic numbers
        final int setX = 310;
        final int setY = 20;
        final int width = 130;
        final int height = 100;

        this.setBackground(Color.blue);
        this.setBounds(setX, setY, width, height);
        final JLabel label = new JLabel("Next Piece");
        label.setForeground(Color.white);
        this.add(label);
    }
}
