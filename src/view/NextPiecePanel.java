package view;

import java.awt.Color;
import java.io.Serial;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * This class represents the panel that displays the next Tetris piece to the user.
 * It extends the {@link javax.swing.JPanel} class.
 * @author Harman Singh
 *         Lucas Perry
 *         Windie Le
 *         Shuaib Ali
 * @version Winter 2023
 */
public class NextPiecePanel extends JPanel {
    @Serial
    private static final long serialVersionUID = 5958912779252169944L;

    /**
     * Constructor for the TetrisPiece class that sets up the panel with a blue
     * background color, a specific size and position, and adds a "Next Piece" label to it.
     */
    public NextPiecePanel() {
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