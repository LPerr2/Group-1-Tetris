package view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.util.Observable;
import java.util.Observer;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;
import model.Point;
import model.TetrisPiece;

/**
 *
 * This class represents the panel that displays the next Tetris piece to the user.
 * It extends the {@link javax.swing.JPanel} class.
 * @author Harman Singh
 *         Lucas Perry
 *         Windie Le
 *         Shuaib Ali
 * @version Winter 2023
 */

public class NextPiecePanel extends JPanel implements Observer {
    /**
     * default serial version UID.
     */
    private static final long serialVersionUID = 1L;

    /**Block Size.*/
    private static final int BLOCK_SIZE = 20;

    /**Default move x axis align.*/
    private static final int MOVE_X = 40;

    /**Default move y axis align.*/
    private static final int MOVE_Y = 30;

    /**Frame width.*/
    private static final int PANEL_WIDTH = 200;

    /**Frame height.*/
    private static final int PANEL_HEIGHT = 200;

    /**Default dimension for the panel.*/
    private static final Dimension SIZE = new Dimension(PANEL_WIDTH, PANEL_HEIGHT);

    /**Object of a class.*/
    private TetrisPiece myNextPiece;

    /**
     * Constructor to initialize the panel.
     *
     */
    public NextPiecePanel() {
        super();

        final TitledBorder border = new TitledBorder("Next Piece");
        border.setTitleJustification(TitledBorder.CENTER);
        border.setTitlePosition(TitledBorder.TOP);
        setBorder(border);
        initalizePanel();
    }

    /**
     * Initializing the Panel.
     */
    public void initalizePanel() {
        setBackground(Color.blue);
        setPreferredSize(SIZE);
    }


    @Override
    protected void paintComponent(final Graphics theG) {
        super.paintComponent(theG);

        if (myNextPiece != null) {
            for (Point p:myNextPiece.getPoints()) {
                int x = (p.x() * BLOCK_SIZE) + ((PANEL_WIDTH / 2) - MOVE_X);
                int y = ((BLOCK_SIZE * myNextPiece.getHeight()) - (BLOCK_SIZE * p.y())) + ((PANEL_HEIGHT / 2) - MOVE_Y);
                Color color;
                switch (myNextPiece.toString()) {
                    case "I":
                        color = Color.BLUE;
                        break;
                    case "O":
                        color = Color.BLUE;
                        break;
                    default:
                        color = Color.pink;
                        break;
                }
                theG.setColor(color);
                theG.fillRect(x, y, BLOCK_SIZE, BLOCK_SIZE);
                theG.setColor(Color.WHITE);
                theG.drawRect(x, y, BLOCK_SIZE, BLOCK_SIZE);
            }
        }
    }

    @Override
    public void update(final Observable theObject, final Object theArg) {
        if (theArg instanceof TetrisPiece) {
            myNextPiece = (TetrisPiece) theArg;
        }
    }
}