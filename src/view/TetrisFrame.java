package view;

import java.io.Serial;
import javax.swing.JFrame;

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
