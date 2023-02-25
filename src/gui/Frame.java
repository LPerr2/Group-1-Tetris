package gui;

import javax.swing.*;
import java.awt.*;

public class Frame extends JFrame {
    public Frame(){
        this.setTitle("Tetris");
        this.setResizable(false);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(null);
        this.setSize(900,800);
        this.add(new TetrisBoard());
        this.add(new TetrisPiece());
        this.add(new OtherInformation());

        this.setJMenuBar(new MenuBar().getMenu());
        this.setVisible(true);
    }

    public static void main (String[] theArgs){
        Frame frame = new Frame();
    }
}
