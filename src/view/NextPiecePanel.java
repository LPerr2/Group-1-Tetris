package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.Serial;
import java.util.Observable;
import java.util.Observer;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;
import model.Board;
import model.Point;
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
public class NextPiecePanel extends JPanel implements Observer, PropertyChangeListener {

    /** Default serial version UID. */
    @Serial
    private static final long serialVersionUID = -8030781040487372151L;

    /** Block Size. */
    private static final int BLOCK_SIZE = 20;

    /** Default move x axis align. */
    private static final int MOVE_X = 40;

    /** Default move y axis align. */
    private static final int MOVE_Y = 30;

    /** Frame width. */
    private static final int PANEL_WIDTH = 200;

    /** Frame height. */
    private static final int PANEL_HEIGHT = 200;

    /** Default dimension for the panel. */
    private static final Dimension SIZE = new Dimension(PANEL_WIDTH, PANEL_HEIGHT);

    /** The width for the rectangle. */
    private static final int RECTANGLE_WIDTH = 50;

    /** The height for the rectangle. */
    private static final int RECTANGLE_HEIGHT = 50;

    /** Object of TetrisPiece class. */
    private TetrisPiece myNextPiece;

    /**
     * Constructor to initialize the panel.
     */
    public NextPiecePanel() {
        super();

        final TitledBorder border = new TitledBorder("Next Piece");
        border.setTitleJustification(TitledBorder.CENTER);
        border.setTitlePosition(TitledBorder.TOP);

        setBorder(border);
        initializePanel();
    }

    public TetrisPiece getNextPiece() {
        return myNextPiece;
    }

    /**
     * Initializing the Panel.
     */
    public void initializePanel() {
        setBackground(Color.blue);
        setPreferredSize(SIZE);
    }


    @Override
    protected void paintComponent(final Graphics theG) {
        super.paintComponent(theG);
        final Color blue = Color.BLUE;
        final Color pink = Color.PINK;

        if (myNextPiece != null) {
            for (Point p:myNextPiece.getPoints()) {
                final int x = (p.x() * BLOCK_SIZE) + ((PANEL_WIDTH / 2) - MOVE_X);
                final int y = ((BLOCK_SIZE * myNextPiece.getHeight()) - (BLOCK_SIZE * p.y())) + ((PANEL_HEIGHT / 2) - MOVE_Y);
                final Color color = switch (myNextPiece.toString()) {
                    case "I" -> blue;
                    case "O" -> blue;
                    default -> pink;
                };
                theG.setColor(color);
                theG.fillRect(x, y, BLOCK_SIZE, BLOCK_SIZE);
                theG.setColor(Color.WHITE);
                theG.drawRect(x, y, BLOCK_SIZE, BLOCK_SIZE);
            }
        }
    }

    @Override
    public void update(final Observable theObject, final Object theArg) {
        if (theArg instanceof TetrisPiece) {
            myNextPiece = (TetrisPiece) theArg;
        }
    }

    @Override
    public void propertyChange(final PropertyChangeEvent theEvt) {
        if (Board.PROPERTY_PIECE_LOCATION.equals(theEvt.getPropertyName())) {
            final TetrisPiece piece = (TetrisPiece) theEvt.getNewValue();


        }
    }

    /**
     * Adds the instantiated object of this class to the list of PropertyChangeListeners
     * in the Board object.
     */
    public void pclUpdate() {

    }

}