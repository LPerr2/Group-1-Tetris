package view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Point;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.Serial;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

import model.Board;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;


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

    /** The default width of the Frame. */
    private static final int DEFAULT_WIDTH = 420;

    /** The default width of the Frame. */
    private static final int DEFAULT_HEIGHT = 560;

    /** Default serial version UID. */
    @Serial
    private static final long serialVersionUID = 5702522255821307328L;

    /** Title of the game JFrame. */
    private static final String WINDOW_TITLE = "Tetris";


    /** Reference to the primary model object (Board). */
    private final Board myBoard = new Board();

    /**
     * Constructor for the TetrisFrame class that sets up the JFrame with a specific size,
     * adds a title, and sets up the layout with the Tetris board, Tetris piece, and other
     * information panels. Also sets up the menu bar.
     */

    /*
    Made Grid Frame non-static because I did not see a reason that it should be.
     */

    public TetrisFrame() {

        super();
        final Dimension preferredFrameSize = new Dimension(DEFAULT_WIDTH, DEFAULT_HEIGHT);
        setPreferredSize(preferredFrameSize);

        //Do we need to keep this?
        /*final Point loc = myBoard.getPieceLocation();
        myPiece = new Ellipse2D.Double(loc.getX() * RECTANGLE_WIDTH, loc.getY() *
        RECTANGLE_HEIGHT, RECTANGLE_WIDTH, RECTANGLE_HEIGHT); */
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

        //Defining parameters of the JFrame object such as close behavior, focusable, etc.
        final TetrisFrame frame = new TetrisFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setFocusable(false);
        //Keep this set to false as our game doesn't implement resizability yet
        frame.setResizable(false);
        frame.setTitle(WINDOW_TITLE);

        //Adding menubar
        frame.setJMenuBar(new MenuBar(myBoard).getMyMenu());

        //Creating a container that holds the side UI elements
        // and placing it and the grid panel into the frame.
        final Box sideContainerBox = new Box(BoxLayout.PAGE_AXIS);
        final Box mainContainerBox = new Box(BoxLayout.LINE_AXIS);
        final BoardPanel boardPanel = new BoardPanel(new Board());
        final NextPiecePanel nextPiecePanel = new NextPiecePanel();
        final OtherPanel otherPanel = new OtherPanel();

        //Adding Grid to the Frame
        sideContainerBox.add(nextPiecePanel);
        sideContainerBox.add(otherPanel);
        mainContainerBox.add(boardPanel);
        mainContainerBox.add(sideContainerBox);
        frame.add(mainContainerBox);
        mainContainerBox.setBorder(new EmptyBorder(8,10,8,10));

        //Adding Observer
        myBoard.addObserver(nextPiecePanel);

        //Starting a new game and displaying the GUI
        myBoard.newGame();

        //this should be the last thing done in the constructor
        frame.pack();
        frame.setVisible(true);

        /*// Adding KeyListener
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(final KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT -> myBoard.moveLeft();
                    case KeyEvent.VK_RIGHT -> myBoard.moveRight();
                    default -> {
                    }
                    // Do nothing
                }
            }
        });
        frame.setFocusable(true);
        frame.requestFocus();*/

        //this should be the last thing done in the constructor
        frame.pack();
        frame.setVisible(true);

    }


    @Override
    public void propertyChange(final PropertyChangeEvent theEvent) {
        if (Board.PROPERTY_PIECE_LOCATION.equals(theEvent.getPropertyName())) {

            final java.awt.Point location = (Point) theEvent.getNewValue();


            repaint();
        }
    }
}