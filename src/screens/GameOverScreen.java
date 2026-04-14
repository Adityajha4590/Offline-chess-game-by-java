package screens;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import main.Main;

public class GameOverScreen {

    private Main app;
    private Scene scene;
    private String reason;
    private int moveCount;

    public GameOverScreen(Main app, String reason, int moveCount) {
        this.app = app;
        this.reason = reason;
        this.moveCount = moveCount;
        buildScene();
    }

    private void buildScene() {
        VBox root = new VBox(30);
        root.setAlignment(Pos.CENTER);
        root.setBackground(new Background(new BackgroundFill(Color.web(Main.THEME_BG_COLOR), CornerRadii.EMPTY, Insets.EMPTY)));

        Label title = new Label("Game Over");
        title.setTextFill(Color.web("#e74c3c")); // Reddish alert color
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 60));

        Label info = new Label(reason);
        info.setTextFill(Color.WHITE);
        info.setFont(Font.font("Segoe UI", 30));

        Label movesInfo = new Label("Total Moves Played: " + moveCount);
        movesInfo.setTextFill(Color.web("#aaaaaa"));
        movesInfo.setFont(Font.font("Segoe UI", 20));

        HBox buttonsBox = new HBox(20);
        buttonsBox.setAlignment(Pos.CENTER);

        Button btnPlayAgain = new Button("Play Again");
        btnPlayAgain.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 20px; -fx-padding: 10 20;");
        btnPlayAgain.setOnAction(e -> app.showModeSelector());

        Button btnMainMenu = new Button("Main Menu");
        btnMainMenu.setStyle("-fx-background-color: #555570; -fx-text-fill: white; -fx-font-size: 20px; -fx-padding: 10 20;");
        btnMainMenu.setOnAction(e -> app.showMainMenu());
        
        buttonsBox.getChildren().addAll(btnPlayAgain, btnMainMenu);

        root.getChildren().addAll(title, info, movesInfo, buttonsBox);

        scene = new Scene(root, Main.WINDOW_WIDTH, Main.WINDOW_HEIGHT);
    }

    public Scene getScene() {
        return scene;
    }
}
