package view;

import model.Board;
import model.Point;

import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RectangularShape;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeListener;
import java.io.Serial;
import javax.swing.*;

/**
 * This class represents a JFrame that displays a Tetris game GUI demo.
 * The frame contains a Tetris board, a Tetris piece, and other information panels.
 * @author Harman Singh
 *         Lucas Perry
 *         Windie Le
 *         Shuaib Ali
 * @version Winter 2023
 */
public class TetrisFrame extends JFrame /*implements PropertyChangeListener*/ {
    @Serial
    private static final long serialVersionUID = 5702522255821307328L;

    /** The width for the rectangle. */
    private static final int RECTANGLE_WIDTH = 50;

    /** The height for the rectangle. */
    private static final int RECTANGLE_HEIGHT = 50;



    /**
     * Holds the String form of the piece location.
     */
    public final String PROPERTY_PIECE_LOCATION = "";

//    /**
//     * Instantiate a board.
//     */
//    private final BoardPanel myBoardPanel;

//    private final RectangularShape myPiece;

    /*
     * Instantiate and add a reference to a javax.swing.Timer object
Determine how often the Timer should "tick"
Add an ActionListener that calls an appropriate method from in
* the Interface defined in Model Update
     */

    /*    Timer myTimer = new Timer(1000, new ActionListener() {
        @Override
        public void actionPerformed(final ActionEvent theEvent) {
            theTetrisBoard.rotateCW();
        }
    });

     */

    /*Add a KeyListener to the JPanel that represent the top-most GUI class
When the user presses/types the key which represents moving a piece left,
call the appropriate method from in the Interface defined in Model Update
When the user presses/types the key which represents moving a piece right,
call the appropriate method from in the Interface defined in Model Update
 */

    /**
     * Constructor for the TetrisFrame class that sets up the JFrame with a specific size,
     * adds a title, and sets up the layout with the Tetris board, Tetris piece, and other
     * information panels. Also sets up the menu bar.
     */
    public TetrisFrame() {
        // Avoid magic numbers
        final int width = 450;
        final int height = 425;
        final Dimension preferredFrameSize = new Dimension(455, 430);

//        myBoardPanel = theBoardPanel;

//        final Point loc = myBoardPanel.getLocation();
//        myPiece = new Ellipse2D.Double(loc.getX() * RECTANGLE_WIDTH, loc.getY() * RECTANGLE_HEIGHT,
//                RECTANGLE_WIDTH, RECTANGLE_HEIGHT);

        setTitle("Tetris");
        setResizable(true);
        setPreferredSize(preferredFrameSize);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //setLayout(null);
        //setSize(new Dimension(myBoard.getWidth() * width, myBoard.getHeight()) * height);
        //setJMenuBar(new MenuBar().getMyMenu());
        //setVisible(true);

    }

    /**
     * Main method to launch the TetrisFrame application.
     * @param theArgs command-line arguments (not used in this application)
     */
    public static void main(final String[] theArgs) {
        SwingUtilities.invokeLater(TetrisFrame::createAndShowGUI);
    }

    private static void createAndShowGUI() {
        //Creating board panel
        final Board board = new Board();
        final BoardPanel boardPanel = new BoardPanel(board);

        //Creating other information panel
        final OtherPanel otherPanel = new OtherPanel();

        //Creating Next Piece Panel
        final NextPiecePanel nextPiecePanel = new NextPiecePanel();

        //creating a tetris frame
        final TetrisFrame frame = new TetrisFrame();

        //adding panels to frame
        frame.add(boardPanel);
        frame.add(otherPanel);
        frame.add(nextPiecePanel);

        frame.setJMenuBar(new MenuBar().getMyMenu());
        frame.pack();
        frame.setVisible(true);
    }

//    @Override
//    public void propertyChange(PropertyChangeEvent evt) {
//
//        if (Board.PROPERTY_PIECE_LOCATION.equals(evt.getPropertyName())) {
//
//            final Point location = (Point) evt.getNewValue();
//
//            myPiece.setFrame(location.x * RECTANGLE_WIDTH,
//                    location.getY() * RECTANGLE_HEIGHT,
//                    RECTANGLE_WIDTH,
//                    RECTANGLE_HEIGHT);
//
//            repaint();
//        }
//    }

}
