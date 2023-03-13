package view;

import model.Block;
import model.Board;
import model.MovableTetrisPiece;

import java.awt.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.Serial;
import java.util.List;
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
public class OtherPanel extends JPanel implements PropertyChangeListener {
    @Serial
    private static final long serialVersionUID = 1205221436623192212L;

    /** Next Piece width. */
    private static final int PANEL_WIDTH = 150;

    /** Next Piece height. */
    private static final int PANEL_HEIGHT = 350;

    /**
     * The number of cleared rows needed to progress to the next level.
     */
    private static final int LEVEL_SCALE = 5;

    /** Default dimension for the panel. */
    private static final Dimension SIZE = new Dimension(PANEL_WIDTH, PANEL_HEIGHT);

    public static final String PROPERTY_CHANGE_LEVEL = "LEVEL++";
    /**
     * The number of rows cleared by the player.
     */
    private int myRowsCounter;

    /**
     * The current level of the player.
     */
    private int myLevelCount = 1;

    private final JLabel myLevelLabel;
    private JLabel myLevel;

    private final JLabel myRowsLabel;
    private JLabel myRows;

    /**
     * Constructor for the OtherInformation class that sets up the panel with
     * a green background color,
     * a specific size and position, and adds an "Info Area" label to it.
     */
    public OtherPanel() {

        super();


        myLevelLabel = new JLabel("LEVEL");
        myLevelLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 30));

        myRowsLabel = new JLabel("ROWS \n CLEARED");
        myRowsLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));

        myLevel = new JLabel();

        myRows = new JLabel();

        initializePanel();
    }
    /**
     * Initializing the Panel.
     */
    public void initializePanel() {
        this.setBackground(Color.GREEN);
        setPreferredSize(SIZE);
        this.setLayout(new GridLayout(4, 1));
        this.add(myLevelLabel);



        myLevel.setText(Integer.toString(myLevelCount));
        this.add(myLevel);

        this.add(myRowsLabel);
        myRows.setText(Integer.toString(myRowsCounter));
        this.add(myRows);



    }

    private void updateLabels() {
        myLevelCount = 1 + (myRowsCounter / LEVEL_SCALE);

        myLevel.setText(Integer.toString(myLevelCount));
        myRows.setText(Integer.toString(myRowsCounter));
    }

    @Override
    protected void paintComponent(final Graphics theGraphics) {
        super.paintComponent(theGraphics);
        updateLabels();
    }


    @Override
    public void propertyChange(final PropertyChangeEvent theEvent) {
        if (Board.PROPERTY_CHANGE_ROW.equals(theEvent.getPropertyName())) {
            myRowsCounter++;
        }
        repaint();
    }
}
