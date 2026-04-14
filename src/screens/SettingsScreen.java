package screens;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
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
import util.SettingsManager;

public class SettingsScreen {

    private Main app;
    private Scene scene;
    private SettingsManager settings;

    public SettingsScreen(Main app) {
        this.app = app;
        this.settings = SettingsManager.getInstance();
        buildScene();
    }

    private void buildScene() {
        VBox root = new VBox(30);
        root.setAlignment(Pos.CENTER);
        root.setBackground(new Background(new BackgroundFill(Color.web(Main.THEME_BG_COLOR), CornerRadii.EMPTY, Insets.EMPTY)));

        Label title = new Label("Settings");
        title.setTextFill(Color.WHITE);
        title.setFont(Font.font("Segoe UI", 40));

        // Theme options
        HBox themeBox = createSettingRow("Board Theme:", createThemeCombo());
        HBox pieceBox = createSettingRow("Piece Style:", createPieceCombo());
        HBox soundBox = createSettingRow("Sound Effects:", createSoundCombo());
        HBox timerBox = createSettingRow("Timer (Mins):", createTimerCombo());

        Button btnSave = new Button("Save & Back");
        btnSave.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-size: 20px; -fx-padding: 10 30; -fx-background-radius: 5;");
        btnSave.setOnAction(e -> {
            settings.saveSettings();
            app.showMainMenu();
        });

        root.getChildren().addAll(title, themeBox, pieceBox, soundBox, timerBox, btnSave);

        scene = new Scene(root, Main.WINDOW_WIDTH, Main.WINDOW_HEIGHT);
    }
    
    private HBox createSettingRow(String labelText, javafx.scene.Node control) {
        HBox box = new HBox(20);
        box.setAlignment(Pos.CENTER);
        Label lbl = new Label(labelText);
        lbl.setTextFill(Color.WHITE);
        lbl.setFont(Font.font(20));
        lbl.setPrefWidth(200);
        box.getChildren().addAll(lbl, control);
        return box;
    }
    
    private ComboBox<String> createThemeCombo() {
        ComboBox<String> combo = new ComboBox<>();
        combo.getItems().addAll("Classic", "Green", "Blue");
        combo.setValue(settings.getBoardTheme());
        combo.setStyle("-fx-font-size: 16px; -fx-pref-width: 150px;");
        combo.setOnAction(e -> settings.setBoardTheme(combo.getValue()));
        return combo;
    }

    private ComboBox<String> createPieceCombo() {
        ComboBox<String> combo = new ComboBox<>();
        combo.getItems().addAll("Drawn", "Unicode");
        combo.setValue(settings.getPieceStyle());
        combo.setStyle("-fx-font-size: 16px; -fx-pref-width: 150px;");
        combo.setOnAction(e -> settings.setPieceStyle(combo.getValue()));
        return combo;
    }
    
    private ComboBox<String> createSoundCombo() {
        ComboBox<String> combo = new ComboBox<>();
        combo.getItems().addAll("On", "Off");
        combo.setValue(settings.isSoundEnabled() ? "On" : "Off");
        combo.setStyle("-fx-font-size: 16px; -fx-pref-width: 150px;");
        combo.setOnAction(e -> settings.setSoundEnabled("On".equals(combo.getValue())));
        return combo;
    }
    
    private ComboBox<Integer> createTimerCombo() {
        ComboBox<Integer> combo = new ComboBox<>();
        combo.getItems().addAll(1, 3, 5, 10, 15, 30, 60);
        combo.setValue(settings.getTimerMins());
        combo.setStyle("-fx-font-size: 16px; -fx-pref-width: 150px;");
        combo.setOnAction(e -> settings.setTimerMins(combo.getValue()));
        return combo;
    }

    public Scene getScene() {
        return scene;
    }
}
