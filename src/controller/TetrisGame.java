
package controller;

import model.Board;
import model.Boardable;
import view.TetrisFrame;

import javax.swing.Timer;

public class TetrisGame {

    private final TetrisFrame myFrame;


    public TetrisGame(final Boardable theBoard, final TetrisFrame theFrame) {
        myFrame = theFrame;
    }

    public TetrisGame() {
        this(new Board(), new TetrisFrame());
    }

    public void runTetris() {
        myFrame.createAndShowGUI();
    }

}
