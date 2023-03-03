package view;

import model.Board;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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
public class TetrisFrame extends JFrame {
    @Serial
    private static final long serialVersionUID = 5702522255821307328L;

    /*
    Instantiate and add a reference to the primary model object (Board)
     */
    private final Board myBoard = new Board();

    /*
     * Instantiate and add a reference to a javax.swing.Timer object
Determine how often the Timer should "tick"
Add an ActionListener that calls an appropriate method from in
* the Interface defined in Model Update
     */

    Timer myTimer = new Timer(1000, new ActionListener() {
        @Override
        public void actionPerformed(final ActionEvent theEvent) {
            myBoard.rotateCW();
        }
    });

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

        this.setTitle("Tetris GUI Test Demo");
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        this.setSize(width, height);

        this.add(new TetrisBoard());
        this.add(new TetrisPiece());
        this.add(new OtherInformation());
        this.setJMenuBar(new MenuBar().getMyMenu());
        this.setVisible(true);

    }

    /**
     * Main method to launch the TetrisFrame application.
     * @param theArgs command-line arguments (not used in this application)
     */
    public static void main(final String[] theArgs) {
        final TetrisFrame frame = new TetrisFrame();
    }
}
