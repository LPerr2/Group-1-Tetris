package view;

import java.awt.*;
import java.io.Serial;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * This class represents a JPanel that displays an "Info Area" label and has a green
 * background color. The panel is positioned at a specific location on the parent container.
 * @author Harman Singh
 *         Lucas Perry
 *         Windie Le
 *         Shuaib Ali
 * @version Winter 2023
 * */
public class OtherPanel extends JPanel {
    @Serial
    private static final long serialVersionUID = 1205221436623192212L;

    /** Next Piece width. */
    private static final int PANEL_WIDTH = 150;

    /** Next Piece height. */
    private static final int PANEL_HEIGHT = 350;

    /** Default dimension for the panel. */
    private static final Dimension SIZE = new Dimension(PANEL_WIDTH, PANEL_HEIGHT);

    /**
     * Constructor for the OtherInformation class that sets up the panel with
     * a green background color,
     * a specific size and position, and adds an "Info Area" label to it.
     */
    public OtherPanel() {
        initializePanel();
    }
    /**
     * Initializing the Panel.
     */
    public void initializePanel() {
        this.setBackground(Color.GREEN);
        setPreferredSize(SIZE);
        final JLabel label = new JLabel("Info Area");
        this.add(label);
    }
}
