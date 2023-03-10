package view;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.Serial;
import javax.swing.*;

import model.Board;
import model.Boardable;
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
public class BoardPanel extends JPanel implements PropertyChangeListener {

    /** Default serial version UID. */
    @Serial
    private static final long serialVersionUID = -1013748546840061936L;

    /** Board width. */
    private static final int PANEL_WIDTH = 250;

    /** Board height. */
    private static final int PANEL_HEIGHT = 500;

    /** Default dimension for the panel. */
    private static final Dimension SIZE = new Dimension(PANEL_WIDTH, PANEL_HEIGHT);

    /** The width of the board in blocks. */
    private static final int BOARD_WIDTH = 10;

    /** The height of the board in blocks. */
    private static final int BOARD_HEIGHT = 20;

    /** The size of a block in pixels. */
    private static final int BLOCK_SIZE = 25;



    /** The 2D array of colors representing the blocks on the board. */
    private final Color[][] myBoard = new Color[BOARD_WIDTH][BOARD_HEIGHT];


    /** The shape to be displayed on the board. */
    private final Color[][] myShape = {{Color.blue, Color.blue, Color.blue},
            {null, Color.blue, null}};

    /** The y-coordinate of the shape. */
    private int myShapeY;

    /**
     * Constructor for the TetrisBoard class that sets up the panel with a red
     * background color,
     * a specific size and position, and adds a "Board Area" label to it.
     */
    public BoardPanel(final Boardable theBoard) {
        initializePanel();

        //Adding the key listener to the Panel.
        addKeyListener(new ControlKeyListener());

        // A timer to update the board state.
        final int delay = 500;
        final Timer timer = new Timer(delay, e -> {
            myShapeY++;
            repaint();
        });
        timer.start();
        System.out.println("End of GridFrame().");
        setFocusable(true);
        requestFocus();
    }

    /**
     * Initializing the Panel.
     */
    public void initializePanel() {
        this.setBackground(Color.ORANGE);
        setPreferredSize(SIZE);
    }
    /**
     //     * Draws the Tetris board with gridlines and blocks.
     //     *
     //     * @param theGraphics the Graphics object to draw on.
     //     */
    @Override
    protected void paintComponent(final Graphics theGraphics) {
        super.paintComponent(theGraphics);
        final int shapeX = 4;

        // Draw the shape
        for (int row = 0; row < myShape.length; row++) {
            for (int col = 0; col < myShape[0].length; col++) {
                if (myShape[row][col] != null) {
                    theGraphics.setColor(myShape[row][col]);

                    theGraphics.fillRect(col * BLOCK_SIZE + shapeX * BLOCK_SIZE,
                            row * BLOCK_SIZE
                                    + myShapeY * BLOCK_SIZE,
                            BLOCK_SIZE, BLOCK_SIZE);
//                    theGraphics.fillRoundRect(BLOCK_SIZE * col
//                            , (myShapeY - col) * BLOCK_SIZE
//                            , BLOCK_SIZE, BLOCK_SIZE, shapeX
//                            , myShapeY);


                }
            }
        }

        // Draw the gridlines in white
        theGraphics.setColor(Color.WHITE);
        for (int row = 0; row <= BOARD_HEIGHT; row++) {
            theGraphics.drawLine(0, BLOCK_SIZE * row, BLOCK_SIZE * BOARD_WIDTH,
                    BLOCK_SIZE * row);
        }
        for (int col = 0; col <= BOARD_WIDTH; col++) {
            theGraphics.drawLine(col * BLOCK_SIZE, 0, col * BLOCK_SIZE,
                    BLOCK_SIZE * BOARD_HEIGHT);
        }

        //Draw the blocks on the board
        for (int row = 0; row < BOARD_HEIGHT; row++) {
            for (int col = 0; col < BOARD_WIDTH; col++) {
                if (myBoard[col][row] != null) {
                    theGraphics.setColor(myBoard[col][row]);
                    theGraphics.fillRect(col * BLOCK_SIZE, row * BLOCK_SIZE,
                            BLOCK_SIZE, BLOCK_SIZE);

                }
            }
        }

    }

    @Override
    public void propertyChange(final PropertyChangeEvent theEvent) {
        if (Board.PROPERTY_PIECE_LOCATION.equals(theEvent.getPropertyName())) {
            final Point location = (Point) theEvent.getNewValue();

        }
    }


    static class ControlKeyListener extends KeyAdapter {
        /**
         * Called when a key is pressed by the user.
         * @param theEvent the event to be processed
         */
        @Override
        public void keyPressed(final KeyEvent theEvent) {
            //moving left
            if (theEvent.getKeyCode() == KeyEvent.VK_A) {
                System.out.println("left");
                //myBoard.left();
            } else if (theEvent.getKeyChar() == KeyEvent.VK_D) {
                //myBoard.right();
                System.out.println("right");
            }

        }
    }
}
