package view;

import java.awt.Color;
import java.awt.Graphics;
import java.io.Serial;
import javax.swing.JPanel;
import javax.swing.Timer;

/**
 * This class represents a Grid Frame component.
 * /**
 *  * @version 2
 * @author Harman Singh
 *         Lucas Perry
 *         Windie Le
 *         Shuaib Ali
 * @version Winter 2023
 *  */

public class GridFrame extends JPanel {

    /** Default serial version UID. */
    @Serial
    private static final long serialVersionUID = -7631148695821694819L;

    /** The width of the board in blocks. */
    private static final int BOARD_WIDTH = 15;

    /** The height of the board in blocks. */
    private static final int BOARD_HEIGHT = 30;

    /** The size of a block in pixels. */
    private static final int BLOCK_SIZE = 21;

    /** The 2D array of colors representing the blocks on the board. */
    private final Color[][] board = new Color[BOARD_WIDTH][BOARD_HEIGHT];

    /** The next piece panel. */
    private final NextPiecePanel myNextPiecePanel = new NextPiecePanel();

    /** The shape to be displayed on the board. */
    private final Color[][] shape = {{Color.blue, Color.blue, Color.blue},
                                     {null, Color.blue, null}};

    /** The y-coordinate of the shape. */
    private int myShapeY;

    /**
     * Creates a new TetrisBoard instance.
     */
    public GridFrame() {
        final Timer timer;
        final int delay = 500;
        timer = new Timer(delay, e -> {
            myShapeY++;
            repaint();
        });
        timer.start();
    }

    /**
     * Draws the Tetris board with gridlines and blocks.
     *
     * @param g the Graphics object to draw on.
     */
    @Override
    protected void paintComponent(final Graphics g) {
        super.paintComponent(g);
        final int shapeX = 4;

        // Draw the background in red
        g.setColor(Color.ORANGE);
        g.fillRect(0, 0, getWidth(), getHeight());

        // Draw the shape
        for (int row = 0; row < shape.length; row++) {
            for (int col = 0; col < shape[0].length; col++) {
                if (shape[row][col] != null) {
                    g.setColor(shape[row][col]);

                    g.fillRect(col * BLOCK_SIZE + shapeX * BLOCK_SIZE, row * BLOCK_SIZE
                                      + myShapeY * BLOCK_SIZE,
                            BLOCK_SIZE, BLOCK_SIZE);
                    g.fillRoundRect(BLOCK_SIZE * col
                            , (myShapeY - col) * BLOCK_SIZE
                            , BLOCK_SIZE, BLOCK_SIZE, shapeX
                            , myShapeY);


                }
            }
        }

        // Draw the gridlines in white
        g.setColor(Color.WHITE);
        for (int row = 0; row < BOARD_HEIGHT; row++) {
            g.drawLine(0, BLOCK_SIZE * row, BLOCK_SIZE * BOARD_WIDTH, BLOCK_SIZE * row);
        }
        for (int col = 0; col < BOARD_WIDTH; col++) {
            g.drawLine(col * BLOCK_SIZE, 0, col * BLOCK_SIZE, BLOCK_SIZE * BOARD_HEIGHT);
        }
        // Draw the blocks on the board
        for (int row = 0; row < BOARD_HEIGHT; row++) {
            for (int col = 0; col < BOARD_WIDTH; col++) {
                if (board[col][row] != null) {
                    g.setColor(board[col][row]);
                    g.fillRect(col * BLOCK_SIZE, row * BLOCK_SIZE, BLOCK_SIZE, BLOCK_SIZE);

                }
            }
        }

    }

}
