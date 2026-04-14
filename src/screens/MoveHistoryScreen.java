package screens;

import engine.Board;
import engine.Move;
import engine.GameState;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import main.Main;
import pieces.Piece;
import util.GameSaver;
import util.SettingsManager;

import java.util.List;

public class MoveHistoryScreen {

    private Main app;
    private Scene scene;
    private Board reconstructedBoard;
    private List<Move> history;
    private int currentStep;
    private GridPane boardGrid;
    private ListView<String> moveListView;

    public MoveHistoryScreen(Main app) {
        this.app = app;
        
        // 1. Check if there's an active game being played right now
        GameState state = app.getActiveGame();
        
        // 2. If not, try loading from save
        if (state == null) {
            state = GameSaver.loadGame();
        }
        
        if (state != null) {
            this.history = state.getBoard().getMoveHistory();
        } else {
            this.history = java.util.Collections.emptyList();
        }
        
        reconstructedBoard = new Board();
        reconstructedBoard.setupStandardBoard();
        currentStep = 0;
        
        buildScene();
        
        // Jump to the end of the game automatically
        while (currentStep < history.size()) {
            stepForward();
        }
    }

    private void buildScene() {
        HBox root = new HBox(40);
        root.setAlignment(Pos.CENTER);
        root.setBackground(new Background(new BackgroundFill(Color.web(Main.THEME_BG_COLOR), CornerRadii.EMPTY, Insets.EMPTY)));
        root.setPadding(new Insets(30));

        // Let's create a stylized board side
        VBox leftSide = new VBox(25);
        leftSide.setAlignment(Pos.CENTER);
        
        Label boardTitle = new Label("Move Replay");
        boardTitle.setTextFill(Color.web("#f0d9b5"));
        boardTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 36));

        boardGrid = new GridPane();
        boardGrid.setAlignment(Pos.CENTER);
        boardGrid.setStyle("-fx-border-color: #555; -fx-border-width: 4; -fx-border-radius: 4; -fx-background-radius: 4;");
        drawBoard();

        HBox controls = new HBox(15);
        controls.setAlignment(Pos.CENTER);

        Button btnPrev = createStyledButton("◄ Prev Step");
        btnPrev.setOnAction(e -> stepBackward());

        Button btnNext = createStyledButton("Next Step ►");
        btnNext.setOnAction(e -> stepForward());

        controls.getChildren().addAll(btnPrev, btnNext);
        leftSide.getChildren().addAll(boardTitle, boardGrid, controls);

        // Right side: Move List
        VBox rightSide = new VBox(20);
        rightSide.setAlignment(Pos.TOP_CENTER);
        rightSide.setPrefWidth(350);
        rightSide.setPadding(new Insets(20));
        rightSide.setStyle("-fx-background-color: #2a2a3e; -fx-background-radius: 10; -fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.5), 10, 0, 0, 5);");

        Label listTitle = new Label("Match History");
        listTitle.setTextFill(Color.WHITE);
        listTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));

        moveListView = new ListView<>();
        // Apply dark styling to ListView via inline CSS (or external if available)
        moveListView.setStyle("-fx-background-color: #1e1e2e; -fx-control-inner-background: #1e1e2e; -fx-border-color: #4a4a6a; -fx-border-radius: 5;");
        moveListView.setCellFactory(lv -> new ListCell<String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle("-fx-background-color: #1e1e2e;");
                } else {
                    setText(item);
                    setTextFill(Color.WHITE);
                    setFont(Font.font("Consolas", 18));
                    setStyle("-fx-background-color: #1e1e2e; -fx-padding: 8; -fx-border-width: 0 0 1 0; -fx-border-color: #2a2a3e;");
                    
                    if (getIndex() == currentStep - 1) {
                        setStyle("-fx-background-color: #3b3b4f; -fx-padding: 8; -fx-border-width: 0 0 1 0; -fx-border-color: #2a2a3e;");
                    }
                }
            }
        });

        if (history.isEmpty()) {
            moveListView.getItems().add("No moves recorded.");
        } else {
            for (int i = 0; i < history.size(); i++) {
                Move m = history.get(i);
                String prefix = (i % 2 == 0) ? ((i/2 + 1) + ". ") : "    ... ";
                moveListView.getItems().add(prefix + m.getAlgebraicNotation());
            }
        }
        
        VBox.setVgrow(moveListView, Priority.ALWAYS);
        
        Button btnBack = new Button("Return to Main Menu");
        btnBack.setFont(Font.font("Segoe UI", 18));
        btnBack.setStyle("-fx-background-color: #e74c3c; -fx-text-fill: white; -fx-background-radius: 8; -fx-padding: 10 20;");
        btnBack.setMaxWidth(Double.MAX_VALUE);
        btnBack.setOnAction(e -> app.showMainMenu());

        rightSide.getChildren().addAll(listTitle, moveListView, btnBack);

        root.getChildren().addAll(leftSide, rightSide);

        scene = new Scene(root, Main.WINDOW_WIDTH, Main.WINDOW_HEIGHT);
    }
    
    private Button createStyledButton(String text) {
        Button btn = new Button(text);
        btn.setFont(Font.font("Segoe UI", 16));
        btn.setStyle("-fx-background-color: #4a4a6a; -fx-text-fill: white; -fx-background-radius: 6; -fx-padding: 10 20;");
        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color: #6a6a8a; -fx-text-fill: white; -fx-background-radius: 6; -fx-padding: 10 20;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color: #4a4a6a; -fx-text-fill: white; -fx-background-radius: 6; -fx-padding: 10 20;"));
        return btn;
    }
    
    private void stepForward() {
        if (currentStep < history.size()) {
            engine.MoveGenerator.executeMove(reconstructedBoard, history.get(currentStep));
            currentStep++;
            drawBoard();
            if (moveListView != null) moveListView.refresh();
            moveListView.scrollTo(currentStep - 1);
        }
    }
    
    private void stepBackward() {
        if (currentStep > 0) {
            reconstructedBoard = new Board();
            reconstructedBoard.setupStandardBoard();
            currentStep--;
            for (int i = 0; i < currentStep; i++) {
                engine.MoveGenerator.executeMove(reconstructedBoard, history.get(i));
            }
            drawBoard();
            if (moveListView != null) moveListView.refresh();
            moveListView.scrollTo(currentStep - 1);
        }
    }

    private void drawBoard() {
        boardGrid.getChildren().clear();
        String theme = SettingsManager.getInstance().getBoardTheme();
        Color darkCol = theme.equals("Green") ? Color.web("#739552") : 
                        theme.equals("Blue") ? Color.web("#4B7399") : Color.web("#b58863");
        Color lightCol = Color.web("#f0d9b5");

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                boolean isLight = (row + col) % 2 == 0;
                StackPane square = new StackPane();
                square.setPrefSize(75, 75);
                square.setBackground(new Background(new BackgroundFill(isLight ? lightCol : darkCol, CornerRadii.EMPTY, Insets.EMPTY)));

                Piece p = reconstructedBoard.getPiece(row, col);
                if (p != null) {
                    Label lblPiece = new Label(getChessSymbol(p));
                    lblPiece.setFont(Font.font(55));
                    lblPiece.setTextFill(p.isWhite() ? Color.WHITE : Color.BLACK);
                    if (!p.isWhite()) {
                        lblPiece.setStyle("-fx-effect: dropshadow(three-pass-box, white, 2, 0.5, 0, 0);");
                    }
                    square.getChildren().add(lblPiece);
                }
                
                // Highlight last move heavily
                if (currentStep > 0 && currentStep <= history.size()) {
                    Move lastM = history.get(currentStep - 1);
                    if ((lastM.startRow == row && lastM.startCol == col) || (lastM.endRow == row && lastM.endCol == col)) {
                        square.setStyle("-fx-background-color: rgba(255, 255, 0, 0.5);");
                    }
                }

                boardGrid.add(square, col, row);
            }
        }
    }
    
    private String getChessSymbol(Piece p) {
        if (p instanceof pieces.King) return p.isWhite() ? "♔" : "♚";
        if (p instanceof pieces.Queen) return p.isWhite() ? "♕" : "♛";
        if (p instanceof pieces.Rook) return p.isWhite() ? "♖" : "♜";
        if (p instanceof pieces.Bishop) return p.isWhite() ? "♗" : "♝";
        if (p instanceof pieces.Knight) return p.isWhite() ? "♘" : "♞";
        if (p instanceof pieces.Pawn) return p.isWhite() ? "♙" : "♟";
        return "";
    }

    public Scene getScene() {
        return scene;
    }
}
