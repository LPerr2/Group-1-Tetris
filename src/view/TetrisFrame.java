package view;

import model.Board;
import model.Boardable;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RectangularShape;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeListener;
import java.io.Serial;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.PlainDocument;

/**
 * This class represents a JFrame that displays a Tetris game GUI demo.
 * The frame contains a Tetris board, a Tetris piece, and other information panels.
 * @author Harman Singh
 *         Lucas Perry
 *         Windie Le
 *         Shuaib Ali
 * @version Winter 2023
 */
public class TetrisFrame extends JFrame implements PropertyChangeListener {
    @Serial
    private static final long serialVersionUID = 5702522255821307328L;

    /**
     * The width for the rectangle.
     */
    private static final int RECTANGLE_WIDTH = 50;

    /**
     * The height for the rectangle.
     */
    private static final int RECTANGLE_HEIGHT = 50;
    /**
     * Panel for editing key.
     */
    private JPanel myPanel;

    private static final GridFrame GRID_FRAME;

    /**
     * Title of the game JFrame
     */
    private static final String WINDOW_TITLE = "Tetris";
    /**
     * left key command to move tetris.
     */
    private String myLeft = "a";
    /**
     * right key command to move tetris.
     */
    private String myRight = "d";
    /**
     * up key command to rotate tetris.
     */
    private String myRotate = "w";
    /**
     * down key command to move tetris.
     */
    private String myDown = "s";
    /**
     * drop key command to move tetris.
     */
    private String myDrop = "";

    /**
     * pause Key.
     */
    private String myPauseKey = "p";

    /**
     * Text field width.
     */
    private final int myTextFieldWidth = 5;

    /**
     * ArrayList to store the key controls.
     */


    /**
     * Holds the String form of the piece location.
     */
    public final String PROPERTY_PIECE_LOCATION = "";

//    private final RectangularShape myPiece;
//    private final Boardable myBoard = null;


    /**Window frame.*/
    private JFrame myFrame;


    /**
     * Constructor for the TetrisFrame class that sets up the JFrame with a specific size,
     * adds a title, and sets up the layout with the Tetris board, Tetris piece, and other
     * information panels. Also sets up the menu bar.
     */
    static {
        GRID_FRAME = new GridFrame();

    }

    public TetrisFrame() {
        /* Avoid magic numbers
        final int width = 450;
        final int height = 425;*/
        final Dimension preferredFrameSize = new Dimension(455, 430);

        /*final Point loc = myBoard.getPieceLocation();
        myPiece = new Ellipse2D.Double(loc.getX() * RECTANGLE_WIDTH, loc.getY() * RECTANGLE_HEIGHT,
        RECTANGLE_WIDTH, RECTANGLE_HEIGHT); */

        setTitle(WINDOW_TITLE);
        //Keep this set to false as our game doesn't implement resizability yet
        setResizable(false);
        setPreferredSize(preferredFrameSize);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


    }

    /**
     * Main method to launch the TetrisFrame application.
     *
     * @param theArgs command-line arguments (not used in this application)
     */
    public static void main(final String[] theArgs) {

        SwingUtilities.invokeLater(() -> new TetrisFrame().createAndShowGUI());
    }

    public void createAndShowGUI() {
//        myKeyControla = new KeyControl(myBoard);
        TetrisFrame myFrame = new TetrisFrame();
        myFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        myFrame.setFocusable(true);
        myFrame.requestFocus();
//        myFrame.addKeyListener(new KeyControlListener());

        Board myBoard = new Board();


        final Box sideContainerBox = new Box(BoxLayout.PAGE_AXIS);
        myFrame.add(GRID_FRAME, BorderLayout.CENTER);
        myFrame.add(sideContainerBox, BorderLayout.EAST);

        NextPiecePanel myNextPiecePanel = new NextPiecePanel();
        OtherPanel otherPanel = new OtherPanel();

        sideContainerBox.add(myNextPiecePanel);
        sideContainerBox.add(otherPanel);

        myBoard.addObserver(myNextPiecePanel);


        myBoard.newGame();

        myFrame.setResizable(true);
        myFrame.pack();
        myFrame.setVisible(true);

    }

    @Override
    public void propertyChange(final PropertyChangeEvent theEvent) {
        if (Board.PROPERTY_PIECE_LOCATION.equals(theEvent.getPropertyName())) {

            final java.awt.Point location = (Point) theEvent.getNewValue();

//            myPiece.setFrame(location.x * RECTANGLE_WIDTH,
//                    location.getY() * RECTANGLE_HEIGHT,
//                    RECTANGLE_WIDTH,
//                    RECTANGLE_HEIGHT);

            repaint();
        }
    }
}