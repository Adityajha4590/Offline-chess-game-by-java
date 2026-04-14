package util;

/**
 * Manages sound effects for the chess game.
 * Uses simple stubs since actual media files are not provided, protecting from crashes.
 */
public class SoundManager {

    public static void playMoveSound() {
        if (!SettingsManager.getInstance().isSoundEnabled()) return;
        // In a full implementation: MediaPlayer player = new MediaPlayer(new Media(new File("move.mp3").toURI().toString()));
        // player.play();
        System.out.println("[SOUND] Move made");
    }

    public static void playCaptureSound() {
        if (!SettingsManager.getInstance().isSoundEnabled()) return;
        System.out.println("[SOUND] Piece captured");
    }

    public static void playCheckSound() {
        if (!SettingsManager.getInstance().isSoundEnabled()) return;
        java.awt.Toolkit.getDefaultToolkit().beep(); // System beep for check
        System.out.println("[SOUND] Check!");
    }
    
    public static void playWinSound() {
        if (!SettingsManager.getInstance().isSoundEnabled()) return;
        System.out.println("[SOUND] Win/Game Over!");
    }
}
