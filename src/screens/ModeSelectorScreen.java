package screens;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.CornerRadii;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import main.Main;

public class ModeSelectorScreen {

    private Main app;
    private Scene scene;

    public ModeSelectorScreen(Main app) {
        this.app = app;
        buildScene();
    }

    private void buildScene() {
        VBox root = new VBox(40);
        root.setAlignment(Pos.CENTER);
        root.setBackground(new Background(new BackgroundFill(Color.web(Main.THEME_BG_COLOR), CornerRadii.EMPTY, Insets.EMPTY)));

        Label title = new Label("Select Game Mode");
        title.setTextFill(Color.WHITE);
        title.setFont(Font.font("Segoe UI", 40));

        // PvP Button
        Button btnPvP = createLargeButton("Player vs Player");
        
        // PvAI Controls
        VBox aiBox = new VBox(15);
        aiBox.setAlignment(Pos.CENTER);
        aiBox.setStyle("-fx-border-color: #555570; -fx-border-radius: 10; -fx-padding: 20;");
        
        Button btnPvAI = createLargeButton("Player vs AI");
        HBox aiOptions = new HBox(15);
        aiOptions.setAlignment(Pos.CENTER);
        
        Label lblDifficulty = new Label("Difficulty:");
        lblDifficulty.setTextFill(Color.WHITE);
        lblDifficulty.setFont(Font.font(18));
        
        ComboBox<String> comboDifficulty = new ComboBox<>();
        comboDifficulty.getItems().addAll("Easy", "Medium", "Hard");
        comboDifficulty.setValue("Medium");
        comboDifficulty.setStyle("-fx-font-size: 16px;");
        
        aiOptions.getChildren().addAll(lblDifficulty, comboDifficulty);
        aiBox.getChildren().addAll(btnPvAI, aiOptions);

        // Timer Toggle
        CheckBox chkTimer = new CheckBox("Enable Timer");
        chkTimer.setTextFill(Color.WHITE);
        chkTimer.setFont(Font.font(18));
        chkTimer.setSelected(false);

        // Action Handlers
        btnPvP.setOnAction(e -> app.showGameBoard(false, null, chkTimer.isSelected()));
        btnPvAI.setOnAction(e -> app.showGameBoard(true, comboDifficulty.getValue(), chkTimer.isSelected()));

        Button btnBack = new Button("Back");
        btnBack.setStyle("-fx-background-color: transparent; -fx-text-fill: #aaa; -fx-font-size: 18px;");
        btnBack.setOnAction(e -> app.showMainMenu());

        root.getChildren().addAll(title, btnPvP, aiBox, chkTimer, btnBack);

        scene = new Scene(root, Main.WINDOW_WIDTH, Main.WINDOW_HEIGHT);
    }
    
    private Button createLargeButton(String text) {
        Button btn = new Button(text);
        btn.setFont(Font.font("Segoe UI", 24));
        btn.setTextFill(Color.WHITE);
        btn.setStyle("-fx-background-color: #4a4a6a; -fx-background-radius: 8; -fx-padding: 15 30;");
        btn.setPrefWidth(350);
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #6a6a8a; -fx-background-radius: 8; -fx-padding: 15 30;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: #4a4a6a; -fx-background-radius: 8; -fx-padding: 15 30;"));
        return btn;
    }

    public Scene getScene() {
        return scene;
    }
}
