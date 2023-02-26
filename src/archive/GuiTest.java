package archive;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.io.Serial;
import javax.swing.*;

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
    @Serial
    private static final long serialVersionUID = -3655189488492755197L;
    /**  The area for the main board. */
    private final BoardArea myBoardArea;
    /**  The area to show the next piece. */
    private final NextArea myNextArea;
    /**  The area to show information. */
    private final InfoArea myInfoArea;

    /**
     * Creates the layout of the GUI.
     */
    public GuiTest() {

        /*super(new GridBagLayout());

        myBoardArea = new BoardArea(Color.RED);
        myNextArea = new NextArea(Color.BLUE);
        myInfoArea = new InfoArea(Color.GREEN);*/

        super(new GridBagLayout());

        myBoardArea = new BoardArea(Color.RED);
        myNextArea = new NextArea(Color.BLUE);
        myInfoArea = new InfoArea(Color.GREEN);

        setLayout(new GridBagLayout());

        // http://bit.ly/3SnmJG1
        final GridBagConstraints pos = new GridBagConstraints();
        pos.gridx = 5;
        pos.gridy = 0;
        add(new BoardArea(Color.RED), pos);
        pos.gridx = 0;
        pos.gridy = 5;
        add(new NextArea(Color.BLUE), pos);
        pos.gridx = 2;
        pos.gridy = 4;
        add(new BoardArea(Color.GREEN), pos);

        //setUpComponents();
    }

    /**
     * Sets up components,
     * we may not even need this method
     */
    public final void setUpComponents() {

    }

    /**
     * Builds a file menu with options and submenus.
     * @param theFrame the containing JFrame
     * @return a "File" menu with assorted options
     */
    private JMenu buildFileMenu(final JFrame theFrame) {
        final JMenu menu = new JMenu("File");

        //adding "new game" and "about" buttons
        menu.add(buildMenuItem("New Game", "New Game Started."));
        menu.add(buildMenuItem("About", "Group: Group 1 \n Members: Harman Singh, Lucas Perry, Windie Lee, Shuab Ali. \n Version: Winter 2023."));

        //creating an exit button to add to the file menu
        final JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(final ActionEvent theEvent) {
                theFrame.dispatchEvent(new WindowEvent(theFrame, WindowEvent.WINDOW_CLOSING));
            }
        });
        menu.add(exitItem);

        return menu;
    }

    /**
     * Helper method to build a menu item which displays a message when pressed
     * @param theItemText the text for the button
     * @param theMessageText the message that is displayed when pressed
     * @return a menu item
     */
    private JMenuItem buildMenuItem(final String theItemText, final String theMessageText) {
        final JMenuItem item = new JMenuItem(theItemText);

        //action listener that creates a pop-up window with the messageText string
        item.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent theEvent) {
                JOptionPane.showMessageDialog(GuiTest.this, theMessageText);
            }
        });

        return item;
    }

}
