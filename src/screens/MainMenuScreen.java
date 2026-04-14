package screens;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import main.Main;
import util.GameSaver;

public class MainMenuScreen {

    private Main app;
    private Scene scene;

    public MainMenuScreen(Main app) {
        this.app = app;
        buildScene();
    }

    private void buildScene() {
        VBox root = new VBox(30);
        root.setAlignment(Pos.CENTER);
        root.setBackground(new Background(new BackgroundFill(Color.web(Main.THEME_BG_COLOR), CornerRadii.EMPTY, Insets.EMPTY)));

        Label title = new Label("♚ CHESS MASTER ♚");
        title.setTextFill(Color.web("#f0d9b5"));
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 54));
        title.setEffect(new DropShadow(5, Color.BLACK));

        Button btnPlay = createMenuButton("Play");
        btnPlay.setOnAction(e -> app.showModeSelector());
        
        Button btnResume = createMenuButton("Resume Game");
        btnResume.setOnAction(e -> {
            if (GameSaver.loadGame() != null) {
                // Resume logic
                app.switchScene(new GameBoardScreen(app, GameSaver.loadGame()).getScene());
            } else {
                btnResume.setText("No Save Found");
            }
        });

        Button btnPuzzles = createMenuButton("Puzzles");
        btnPuzzles.setOnAction(e -> app.showPuzzleScreen());

        Button btnHistory = createMenuButton("Move History");
        btnHistory.setOnAction(e -> app.showMoveHistory());

        Button btnSettings = createMenuButton("Settings");
        btnSettings.setOnAction(e -> app.showSettings());

        Button btnQuit = createMenuButton("Quit");
        btnQuit.setOnAction(e -> app.quitGame());

        root.getChildren().addAll(title, btnPlay, btnResume, btnPuzzles, btnHistory, btnSettings, btnQuit);

        scene = new Scene(root, Main.WINDOW_WIDTH, Main.WINDOW_HEIGHT);
    }
    
    private Button createMenuButton(String text) {
        Button btn = new Button(text);
        btn.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 24));
        btn.setTextFill(Color.WHITE);
        btn.setStyle("-fx-background-color: #3b3b4f; -fx-background-radius: 10; -fx-padding: 10 40 10 40;");
        btn.setPrefWidth(300);
        
        // Hover effects
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #555570; -fx-background-radius: 10; -fx-padding: 10 40 10 40;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: #3b3b4f; -fx-background-radius: 10; -fx-padding: 10 40 10 40;"));
        
        return btn;
    }

    public Scene getScene() {
        return scene;
    }
}
