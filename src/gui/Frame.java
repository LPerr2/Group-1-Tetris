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
        this.setVisible(true);
        this.add(new TetrisBoard());
        this.add(new TetrisPiece());
        this.add(new OtherInformation());
    }

    public static void main (String[] theArgs){
        Frame frame = new Frame();
    }
}
