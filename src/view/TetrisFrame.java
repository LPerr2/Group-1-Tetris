package view;

import java.io.Serial;
import javax.swing.JFrame;

/**
 * Constructs and runs the tetris gui.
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
     * Constructs the gui window.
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

    public static void main(final String[] theArgs) {
        final TetrisFrame frame = new TetrisFrame();
    }
}
