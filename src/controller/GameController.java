
package controller;

import model.Board;
import model.Boardable;
import view.TetrisFrame;

public class GameController {

    private final Boardable myBoard;

    private final TetrisFrame myFrame;

    public GameController(final Boardable myBoard, final TetrisFrame myFrame) {
        this.myBoard = myBoard;
        this.myFrame = myFrame;
    }

    public GameController() {
        this(new Board(), new TetrisFrame());
    }

    private void updateView() {

    }

}
