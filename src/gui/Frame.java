package gui;

import javax.swing.*;

public class Frame extends JFrame {
    public Frame(){
        this.setTitle("Tetris GUI Test Demo");
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        this.setSize(450,425);
        this.add(new TetrisBoard());
        this.add(new TetrisPiece());
        this.add(new OtherInformation());

        this.setJMenuBar(new MenuBar().getMyMenu());
        this.setVisible(true);
    }

    public static void main (String[] theArgs){
        Frame frame = new Frame();
    }
}
