package view;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.io.Serial;
import javax.swing.*;

import static java.awt.GridBagConstraints.RELATIVE;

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
 * @noinspection checkstyle:Indentation
 */
public class GuiTest extends JPanel {

    /**  The area for the main board. */



        private JPanel boardArea;
        private JPanel nextArea;
        private JPanel infoArea;

    public GuiTest() {


            BorderLayout layout = new BorderLayout();
            layout.setHgap(-10); // set the horizontal gap between components
            layout.setVgap(-10); // set the vertical gap between components
        boardArea = new JPanel();
        nextArea = new JPanel();
        infoArea = new JPanel();
        createBoardArea();
        createNextArea();
        createInfoArea();
            setLayout(layout);

            add(boardArea, BorderLayout.CENTER);
            add(nextArea, BorderLayout.EAST);
        }
        private void createBoardArea () {
            boardArea.setBackground(Color.RED);
            boardArea.setPreferredSize(new Dimension(200, 200));
            boardArea.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        }
        private void createNextArea () {

            nextArea.setBackground(Color.GREEN);
            nextArea.setPreferredSize(new Dimension(50, 150));
            nextArea.add(infoArea);
        }

        private void createInfoArea () {
            infoArea.setBackground(Color.BLUE);
            infoArea.setPreferredSize(new Dimension(50, 50));
            infoArea.setBorder(BorderFactory.createLineBorder(Color.BLACK));


        }


    private void setUpComponents() {
//        GridBagConstraints cons = new GridBagConstraints();
//        //updating constraints for the board area label
//        cons.gridx = 0;
//        cons.gridy = 0;
//        //vertical component
//        cons.gridheight = 5;
//        //horizontal component
//        cons.gridwidth = 1;
//
//        this.add(myBoardArea, cons);
//
//        //updating constraints for the next area label
//        cons.gridx = RELATIVE;
//        cons.gridy = 2;
//        cons.gridheight = 1;
//        cons.gridwidth = 1;
//        this.add(myNextArea, cons);
//
//        //updating constraints for the info area label
//        cons.gridx = 1;
//        cons.gridy = RELATIVE;
//        cons.gridheight = 1;
//        cons.gridwidth = 1;
//        this.add(myInfoArea, cons);
//
//        setBorder(BorderFactory.createEmptyBorder(
//                20, 20, 20, 20));

}

    private JMenuBar buildMenu(final JFrame theFrame) {
        final JMenuBar menu = new JMenuBar();

        menu.add(buildFileMenu(theFrame));

        return menu;
    }


    private static void createAndShowGUI() {
        //Create and set up the window.
        final JFrame frame = new JFrame("Tetris GUI Test Demo");

        frame.setLayout(new GridLayout(0, 1));

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //Create and set up the content pane.
        final GuiTest newContentPane = new GuiTest();
        newContentPane.setOpaque(true); //content panes must be opaque
        frame.setContentPane(newContentPane);
        frame.setJMenuBar(newContentPane.buildMenu(frame));

        //Display the window.
        frame.pack();
        frame.setVisible(true);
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

    @Serial
    private static final long serialVersionUID = -3655189488492755197L;



    public static void main(final String[] theArgs) {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.metal.MetalLookAndFeel");
        } catch (final UnsupportedLookAndFeelException ex) {
            ex.printStackTrace();
        } catch (final IllegalAccessException ex) {
            ex.printStackTrace();
        } catch (final InstantiationException ex) {
            ex.printStackTrace();
        } catch (final ClassNotFoundException ex) {
            ex.printStackTrace();
        }

        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                createAndShowGUI();
            }
        });

    }

}
