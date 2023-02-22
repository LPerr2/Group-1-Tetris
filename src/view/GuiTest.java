package view;

import java.awt.*;
import java.io.Serial;
import javax.swing.JPanel;

/**
 * A file menu with all expected user options, for example: "New Game" , "Exit", "About", etc.
 *
 *
 *
 * GUI Regions:
 *  Region for the board
 *      Color: Red
 *  Region for the NEXT piece
 *      Color: Blue
 *  Region for other information
 *      Smaller than the board itself
 *      Color: Green
 *
 * @author Harman Singh
 *         Lucas Perry
 *         Windie Lee
 *         Shuaib Ali
 * @version Winter 2023
 */
public class GuiTest extends JPanel {

    /**  The area for the main board. */
    private final BoardArea myBoardArea;
    /**  The area to show the next piece. */
    private final NextArea myNextArea;
    /**  The area to show information. */
    private final InfoArea myInfoArea;
    @Serial
    private static final long serialVersionUID = -3655189488492755197L;

    public GuiTest() {
        super(new GridBagLayout());

        myBoardArea = new BoardArea(Color.RED);
        myNextArea = new NextArea(Color.BLUE);
        myInfoArea = new InfoArea(Color.GREEN);

        setUpComponents();
    }
    public final void setUpComponents() {

    }
}
