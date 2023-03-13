package view;

import java.awt.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.Serial;
import java.util.Observable;
import java.util.Observer;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import model.Board;
import model.Point;
import model.Rotation;
import model.TetrisPiece;

/**
 *
 * This class represents the panel that displays the next Tetris piece to the user.
 * It extends the {@link javax.swing.JPanel} class.
 * @author Harman Singh
 *         Lucas Perry
 *         Windie Le
 *         Shuaib Ali
 * @version Winter 2023
 */
public class NextPiecePanel extends JPanel implements PropertyChangeListener {

    /** Default serial version UID. */
    @Serial
    private static final long serialVersionUID = -8030781040487372151L;

    /** Block Size. */
    private static final int BLOCK_SIZE = 20;

    /** Default move x axis align. */
    private static final int MOVE_X = 40;

    /** Default move y axis align. */
    private static final int MOVE_Y = 30;

    /** Next Piece width. */
    private static final int PANEL_WIDTH = 150;

    /** Next Piece height. */
    private static final int PANEL_HEIGHT = 150;

    /** Default dimension for the panel. */
    private static final Dimension SIZE = new Dimension(PANEL_WIDTH, PANEL_HEIGHT);

    /** Object of TetrisPiece class. */
    private TetrisPiece myNextPiece;

    /**
     * Constructor to initialize the panel.
     */
    public NextPiecePanel() {
        super();
        initializePanel();
    }

    public TetrisPiece getNextPiece() {
        return myNextPiece;
    }

    /**
     * Initializing the Panel.
     */
    public void initializePanel() {
        this.setBackground(Color.BLUE);
        setPreferredSize(SIZE);
        final JLabel label = new JLabel("Next Piece");
        label.setForeground(Color.WHITE);
        this.add(label);
    }


    @Override
    protected void paintComponent(final Graphics theG) {
        super.paintComponent(theG);

        Graphics2D g2d = (Graphics2D) theG;

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2d.setStroke(new BasicStroke((float) 0.5));
        g2d.setColor(Color.CYAN);


        if (myNextPiece != null) {
            final int offsetX = 2;
            final int offsetY = 1;

            for (final int[] square : myNextPiece.getPointsByRotation(Rotation.NONE)) {
                final int x = square[0];
                final int y = square[1];

                //Draw the actual Piece
                g2d.setColor(Color.magenta);
                g2d.fill3DRect((x + offsetX) * BLOCK_SIZE,
                        (y + offsetY) * BLOCK_SIZE,
                        BLOCK_SIZE, BLOCK_SIZE, true);

                //Draw the black outline
                g2d.setColor(Color.BLACK);
                g2d.setStroke(new BasicStroke((float) 1));
                g2d.drawRect((x + offsetX) * BLOCK_SIZE,
                        (y + offsetY) * BLOCK_SIZE,
                        BLOCK_SIZE, BLOCK_SIZE);

            }

        }
    }

    @Override
    public void propertyChange(final PropertyChangeEvent theEvent) {
        if (Board.PROPERTY_CHANGE_NEXT.equals(theEvent.getPropertyName())) {
            myNextPiece = (TetrisPiece) theEvent.getNewValue();
        } else if (MenuBar.PROPERTY_CHANGE_NEXT_COLOR.equals(theEvent.getPropertyName())) {
            final Color color = (Color) theEvent.getNewValue();
            this.setBackground(color);
        }
        repaint();
    }

}