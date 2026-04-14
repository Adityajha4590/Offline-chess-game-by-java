package screens;

import javafx.animation.FadeTransition;
import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.util.Duration;
import main.Main;

public class SplashScreen {

    private Main app;
    private Scene scene;

    public SplashScreen(Main app) {
        this.app = app;
        buildScene();
    }

    private void buildScene() {
        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: " + Main.THEME_BG_COLOR + ";");

        Label title = new Label("♟ JAVA CHESS");
        title.setTextFill(Color.web("#f0d9b5"));
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 64));

        root.getChildren().add(title);
        StackPane.setAlignment(title, Pos.CENTER);

        scene = new Scene(root, Main.WINDOW_WIDTH, Main.WINDOW_HEIGHT);

        // Fade in
        FadeTransition fadeIn = new FadeTransition(Duration.seconds(1), root);
        fadeIn.setFromValue(0.0);
        fadeIn.setToValue(1.0);

        // Fade out
        FadeTransition fadeOut = new FadeTransition(Duration.seconds(1), root);
        fadeOut.setFromValue(1.0);
        fadeOut.setToValue(0.0);
        fadeOut.setDelay(Duration.seconds(1)); // Wait 1 second before fading out
        
        fadeIn.setOnFinished(e -> fadeOut.play());
        fadeOut.setOnFinished(e -> Platform.runLater(() -> app.showMainMenu()));

        fadeIn.play();
    }

    public Scene getScene() {
        return scene;
    }
}
