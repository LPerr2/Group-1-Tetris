package view;

import java.awt.Color;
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
public class OtherInformation extends JPanel {
    @Serial
    private static final long serialVersionUID = 1205221436623192212L;

    /**
     * Constructor for the OtherInformation class that sets up the panel with
     * a green background color,
     * a specific size and position, and adds an "Info Area" label to it.
     */
    public OtherInformation() {
        // Avoid magic numbers
        final int setX = 310;
        final int setY = 120;
        final int width = 130;
        final int height = 250;

        this.setBackground(Color.green);
        this.setBounds(setX, setY, width, height);
        final JLabel label = new JLabel("Info Area");
        this.add(label);
    }
}
