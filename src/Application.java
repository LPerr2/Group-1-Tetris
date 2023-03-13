import controller.TetrisGame;

public final class Application {
    private Application() { }

    public static void main(final String[] theArgs) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            final TetrisGame game = new TetrisGame();
            game.runTetris();
        });
    }
}
