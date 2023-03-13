package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridLayout;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.Serial;
import javax.swing.JLabel;
import javax.swing.JPanel;
import model.Board;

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

    /** The Property Change variable for changing the level. */
    public static final String PROPERTY_CHANGE_LEVEL = "LEVEL++";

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

    /** The number of rows cleared by the player. */
    private int myRowsCounter;

    /** The current level of the player. */
    private int myLevelCount = 1;
    /** The current number of rows left to complete until level up. */
    private int myRowsLeft = LEVEL_SCALE;

    /** The number of points the player has. */

    private int myPoints;

    /**  The label for the text saying level. */
    private final JLabel myLevelLabel;

    /** The label for the level. */
    private final JLabel myLevel;

    /** The label for the text saying level. */
    private final JLabel myRowsLabel;

    /** The label for the rows. */
    private final JLabel myRows;

    private final JLabel myPointsLabel;
    private final JLabel myPointsCountLabel;

    /**
     * Constructor for the OtherInformation class that sets up the panel with
     * a green background color,
     * a specific size and position, and adds an "Info Area" label to it.
     */
    public OtherPanel() {

        super();
        final int fontSize = 20;

        myLevelLabel = new JLabel("LEVEL");
        myLevelLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, fontSize));

        myRowsLabel = new JLabel("<html>ROWS <br> CLEARED:</html>");
        myRowsLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, fontSize));

        myPointsLabel = new JLabel("POINTS: ");
        myPointsLabel.setFont(new Font(Font.SANS_SERIF, Font.BOLD, fontSize));

        myLevel = new JLabel();

        myRows = new JLabel();

        myPointsCountLabel = new JLabel();

        initializePanel();
    }

    /** Initializing the Other Panel. */

    public void initializePanel() {
        final int rows = 6;
        this.setBackground(Color.GREEN);
        setPreferredSize(SIZE);
        this.setLayout(new GridLayout(rows, 1));

        this.add(myLevelLabel);
        myLevel.setText(Integer.toString(myLevelCount));
        this.add(myLevel);

        this.add(myRowsLabel);
        myRows.setText(Integer.toString(myRowsCounter));
        this.add(myRows);

        this.add(myPointsLabel);
        myPointsCountLabel.setText(Integer.toString(myPoints));
        this.add(myPointsCountLabel);

    }

    private void updateLabels() {
        myLevel.setText(Integer.toString(myLevelCount));
        myRows.setText(Integer.toString(myRowsCounter));
        myPointsCountLabel.setText(Integer.toString(myPoints));
    }

    private void updateStats() {
        myLevelCount = 1 + (myRowsCounter / LEVEL_SCALE);

        myRowsLeft = myRowsCounter - (myLevelCount * LEVEL_SCALE);

        if (myRowsLeft == 4) {
            myPoints += 40 * myLevelCount;
        } else if (myRowsLeft == 3) {
            myPoints += 100 * myLevelCount;
        } else if (myRowsLeft == 2) {
            myPoints += 300 * myLevelCount;
        } else if (myRowsLeft == 1) {
            myPoints += 1200 * myLevelCount;
        }

        updateLabels();
    }

    @Override
    protected void paintComponent(final Graphics theGraphics) {
        super.paintComponent(theGraphics);
        updateStats();
    }

    @Override
    public void propertyChange(final PropertyChangeEvent theEvent) {
        if (Board.PROPERTY_CHANGE_ROW.equals(theEvent.getPropertyName())) {
            myRowsCounter++;
            myRowsLeft--;
        } else if (Board.PROPERTY_CHANGE_FREEZE.equals(theEvent.getPropertyName())) {
            myPoints += 4;
        }
        repaint();
    }
}
