//package view;
//
//import java.awt.Color;
//import java.awt.Graphics;
//import java.awt.event.KeyAdapter;
//import java.awt.event.KeyEvent;
//import java.beans.PropertyChangeEvent;
//import java.beans.PropertyChangeListener;
//import java.io.Serial;
//import javax.swing.JPanel;
//import javax.swing.Timer;
//import model.Board;
//import model.Boardable;
//import model.Point;
//
///**
// * This class represents a Grid Frame component.
// * /**
// *  * @version 2
// * @author Harman Singh
// *         Lucas Perry
// *         Windie Le
// *         Shuaib Ali
// * @version Winter 2023
// *  */
//
//public class GridFrame extends JPanel implements PropertyChangeListener {
//
//    @Serial
//    private static final long serialVersionUID = 1006560831443256905L;
//
//    /** The width of the board in blocks. */
//    private static final int BOARD_WIDTH = 15;
//
//    /** The height of the board in blocks. */
//    private static final int BOARD_HEIGHT = 30;
//
//    /** The size of a block in pixels. */
//    private static final int BLOCK_SIZE = 21;
//
//    /** The 2D array of colors representing the blocks on the board. */
//    private final Color[][] myBoard = new Color[BOARD_WIDTH][BOARD_HEIGHT];
//
//
//    /** The shape to be displayed on the board. */
//    private final Color[][] myShape = {{Color.blue, Color.blue, Color.blue},
//                                       {null, Color.blue, null}};
//
//    /** The y-coordinate of the shape. */
//    private int myShapeY;
//
//    /**
//     * Creates a new TetrisBoard instance.
//     */
//    public GridFrame(final Boardable theBoard) {
//        super();
//
//        //Adding the key listener to the Panel.
////        addKeyListener(new ControlKeyListener());
//
//        // A timer to update the board state.
//        final int delay = 500;
//        final Timer timer = new Timer(delay, e -> {
//            myShapeY++;
//            repaint();
//        });
//        timer.start();
//        System.out.println("End of GridFrame().");
//        setFocusable(true);
//        requestFocus();
//    }
//
//    /**
//     * Draws the Tetris board with gridlines and blocks.
//     *
//     * @param theGraphics the Graphics object to draw on.
//     */
//    @Override
//    protected void paintComponent(final Graphics theGraphics) {
//        super.paintComponent(theGraphics);
//        final int shapeX = 4;
//
//        // Draw the background in red
//        theGraphics.setColor(Color.orange);
//        theGraphics.fillRect(0, 0, getWidth(), getHeight());
//
//        // Draw the shape
//        for (int row = 0; row < myShape.length; row++) {
//            for (int col = 0; col < myShape[0].length; col++) {
//                if (myShape[row][col] != null) {
//                    theGraphics.setColor(myShape[row][col]);
//
//                    theGraphics.fillRect(col * BLOCK_SIZE + shapeX * BLOCK_SIZE,
//                            row * BLOCK_SIZE
//                                      + myShapeY * BLOCK_SIZE,
//                            BLOCK_SIZE, BLOCK_SIZE);
//                    theGraphics.fillRoundRect(BLOCK_SIZE * col
//                            , (myShapeY - col) * BLOCK_SIZE
//                            , BLOCK_SIZE, BLOCK_SIZE, shapeX
//                            , myShapeY);
//
//
//                }
//            }
//        }
//
//        // Draw the gridlines in white
//        theGraphics.setColor(Color.WHITE);
//        for (int row = 0; row < BOARD_HEIGHT; row++) {
//            theGraphics.drawLine(0, BLOCK_SIZE * row, BLOCK_SIZE * BOARD_WIDTH,
//                    BLOCK_SIZE * row);
//        }
//        for (int col = 0; col < BOARD_WIDTH; col++) {
//            theGraphics.drawLine(col * BLOCK_SIZE, 0, col * BLOCK_SIZE,
//                    BLOCK_SIZE * BOARD_HEIGHT);
//        }
//        // Draw the blocks on the board
//        for (int row = 0; row < BOARD_HEIGHT; row++) {
//            for (int col = 0; col < BOARD_WIDTH; col++) {
//                if (myBoard[col][row] != null) {
//                    theGraphics.setColor(myBoard[col][row]);
//                    theGraphics.fillRect(col * BLOCK_SIZE, row * BLOCK_SIZE,
//                            BLOCK_SIZE, BLOCK_SIZE);
//
//                }
//            }
//        }
//
//    }
//
//
//    @Override
//    public void propertyChange(final PropertyChangeEvent theEvent) {
//        if (Board.PROPERTY_PIECE_LOCATION.equals(theEvent.getPropertyName())) {
//            final Point location = (Point) theEvent.getNewValue();
//
//        }
//    }
//
//
//    static class ControlKeyListener extends KeyAdapter {
//        /**
//         * Called when a key is pressed by the user.
//         * @param theEvent the event to be processed
//         */
//        @Override
//        public void keyPressed(final KeyEvent theEvent) {
//            //moving left
//            if (theEvent.getKeyCode() == KeyEvent.VK_A) {
//                System.out.println("left");
//                //myBoard.left();
//            } else if (theEvent.getKeyChar() == KeyEvent.VK_D) {
//                //myBoard.right();
//                System.out.println("right");
//            }
//
//        }
//    }
//
//}
