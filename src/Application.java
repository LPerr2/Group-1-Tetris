import controller.TetrisGame;

public final class Application {
    private Application() { };

    public static void main(final String[] theArgs) {
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                final TetrisGame game = new TetrisGame();
                game.runTetris();
            }
        });
    }
}
