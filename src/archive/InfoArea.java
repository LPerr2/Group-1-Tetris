package archive;

import java.awt.Color;
import java.awt.Dimension;
import java.io.Serial;
import javax.swing.BorderFactory;
import javax.swing.JLabel;

/**
 *
 *
 * @author Harman Singh
 *         Lucas Perry
 *         Windie Lee
 *         Shuaib Ali
 * @version Winter 2023
 */
public class InfoArea extends JLabel {
    @Serial
    private static final long serialVersionUID = 64340280164006567L;
    /** The default width value. */
    private static final int WIDTH = 100;
    /** The default height value. */
    private static final int HEIGHT = 50;
    /** The minimum size this component should be. */
    private static final Dimension MIN_SIZE = new Dimension(WIDTH, HEIGHT);

    /**
     *
     * @param theColor the color of the area that contains relevant information.
     */
    public InfoArea(final Color theColor) {
        super();
        setBackground(theColor);
        setOpaque(true);
        setBorder(BorderFactory.createLineBorder(Color.black));
    }
}
