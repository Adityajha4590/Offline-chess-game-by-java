package main;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.stage.Stage;
import screens.SplashScreen;
import screens.MainMenuScreen;
import screens.ModeSelectorScreen;
import screens.GameBoardScreen;
import screens.PuzzleScreen;
import screens.GameOverScreen;
import screens.MoveHistoryScreen;
import screens.SettingsScreen;
import util.SettingsManager;
import engine.GameState;

/**
 * Main application entry point for the offline JavaFX Chess Game.
 */
public class Main extends Application {

    private static Stage primaryStage;
    private GameState activeGame;
    
    // Define constants for the dark theme visual consistency

    public static final String THEME_BG_COLOR = "#1e1e2e"; // Dark elegant background
    public static final int WINDOW_WIDTH = 1000;
    public static final int WINDOW_HEIGHT = 800;

    @Override
    public void start(Stage stage) {
        primaryStage = stage;
        primaryStage.setTitle("JavaFX Offline Chess Game");
        primaryStage.setResizable(false);
        
        // Load initial settings
        SettingsManager.getInstance().loadSettings();

        // Start with the splash screen
        switchScene(new SplashScreen(this).getScene());
        
        primaryStage.show();
    }
    
    /**
     * Switch the current scene of the main window.
     */
    public void switchScene(Scene newScene) {
        primaryStage.setScene(newScene);
    }
    
    public void setActiveGame(GameState game) {
        this.activeGame = game;
    }
    
    public GameState getActiveGame() {
        return activeGame;
    }
    
    // Scene navigation methods to be invoked by various UI controllers
    
    public void showMainMenu() {
        switchScene(new MainMenuScreen(this).getScene());
    }
    
    public void showModeSelector() {
        switchScene(new ModeSelectorScreen(this).getScene());
    }
    
    public void showGameBoard(boolean isVsAI, String aiDifficulty, boolean useTimer) {
        switchScene(new GameBoardScreen(this, isVsAI, aiDifficulty, useTimer).getScene());
    }
    
    public void showPuzzleScreen() {
        switchScene(new PuzzleScreen(this).getScene());
    }
    
    public void showGameOver(String reason, int moveCount) {
        switchScene(new GameOverScreen(this, reason, moveCount).getScene());
    }

    public void showMoveHistory() {
        switchScene(new MoveHistoryScreen(this).getScene());
    }
    
    public void showSettings() {
        switchScene(new SettingsScreen(this).getScene());
    }
    
    public void quitGame() {
        Platform.exit();
        System.exit(0);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
