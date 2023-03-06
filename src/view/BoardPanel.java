package view;

import model.Boardable;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.Serial;
import java.security.Key;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * This class represents a JPanel that displays a "Board Area" label and has a red
 * background color.
 * The panel is positioned at a specific location on the parent container.
 * @author Harman Singh
 *         Lucas Perry
 *         Windie Le
 *         Shuaib Ali
 * @version Winter 2023
 * */
public class BoardPanel extends JPanel implements KeyListener {

    /** Default serial version UID. */
    @Serial
    private static final long serialVersionUID = -1013748546840061936L;
    private final Boardable myBoard;

    /**
     * Constructor for the TetrisBoard class that sets up the panel with a red
     * background color,
     * a specific size and position, and adds a "Board Area" label to it.
     */
    public BoardPanel(final Boardable theBoard) {
        super();
        myBoard = theBoard;
        addKeyListener(this);

        // Avoid magic numbers
        final int setX = 10;
        final int setY = 20;
        final int width = 300;
        final int height = 350;

        this.setBackground(Color.WHITE);
        this.setBounds(setX, setY, width, height);
        final JLabel label = new JLabel("Board Area");
        label.setForeground(Color.black);
        this.add(label);
        setFocusable(true);
        requestFocus();
    }

    public void keyTyped(final KeyEvent theEvent) {
        //moving left
        if (theEvent.getKeyCode() == 'a') {
            myBoard.left();
        } else if (theEvent.getKeyChar() == 'd') {
            myBoard.right();
        }
    }

    public void keyPressed(final KeyEvent theEvent) {
        //moving left
        if (theEvent.getKeyCode() == 'a') {
            myBoard.left();
        } else if (theEvent.getKeyChar() == 'd') {
            myBoard.right();
        }
    }

    public void keyReleased(final KeyEvent theEvent) {

    }
}
