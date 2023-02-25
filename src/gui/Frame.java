package gui;

import java.io.Serial;
import javax.swing.JFrame;

public class Frame extends JFrame {
    @Serial
    private static final long serialVersionUID = 5702522255821307328L;

    public Frame() {
        final int width = 900;
        final int height = 800;
        this.setTitle("Tetris");
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        this.setSize(width, height);
        this.add(new TetrisBoard());
        this.add(new TetrisPiece());
        this.add(new OtherInformation());

        this.setJMenuBar(new MenuBar().getMenu());
        this.setVisible(true);
    }

    public static void main(final String[] theArgs) {
        final Frame frame = new Frame();
    }
}
