package view;

import model.Boardable;

import java.awt.Color;
import java.io.Serial;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * This class represents a JPanel that displays a "Board Area" label and has a red
 * background color.
 * The panel is positioned at a specific location on the parent container.
 * @author Harman Singh
 *         Lucas Perry
 *         Windie Le
 *         Shuaib Ali
 * @version Winter 2023
 * */
public class TetrisBoard extends JPanel {
    @Serial
    private static final long serialVersionUID = -1013748546840061936L;

    private final Boardable myBoard;

    /**
     * Constructor for the TetrisBoard class that sets up the panel with a red
     * background color,
     * a specific size and position, and adds a "Board Area" label to it.
     */
    public TetrisBoard(final Boardable theBoard) {
        super();
        myBoard = theBoard;

        // Avoid magic numbers
        final int setX = 10;
        final int setY = 20;
        final int width = 300;
        final int height = 350;

        this.setBackground(Color.WHITE);
        this.setBounds(setX, setY, width, height);
        final JLabel label = new JLabel("Board Area");
        label.setForeground(Color.white);
        this.add(label);
        setFocusable(true);
        requestFocus();
    }
}
