package screens;

import engine.Board;
import engine.Move;
import engine.MoveGenerator;
import javafx.animation.PauseTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.util.Duration;
import main.Main;
import pieces.*;
import puzzle.Puzzle;
import puzzle.PuzzleLibrary;
import util.SoundManager;
import util.SettingsManager;

import java.util.List;

public class PuzzleScreen {

    private Main app;
    private Scene scene;
    private Puzzle currentPuzzle;
    private int solutionIndex;
    
    private Board puzzleBoard;
    private boolean isWhiteTurn;

    private GridPane boardGrid;
    private int selectedRow = -1;
    private int selectedCol = -1;
    private List<Move> legalMovesForSelected = null;
    
    private Label infoLabel;
    private Label feedbackLabel;
    private ListView<String> puzzleListView;
    private Button btnHint;
    private Button btnRestart;
    private Button btnNext;

    public PuzzleScreen(Main app) {
        this.app = app;
        buildScene();
        // Load the first puzzle by default to prevent empty abyss
        if (!PuzzleLibrary.getPuzzles().isEmpty()) {
            puzzleListView.getSelectionModel().select(0);
            loadPuzzle(PuzzleLibrary.getPuzzles().get(0));
        }
    }

    private void buildScene() {
        BorderPane root = new BorderPane();
        root.setBackground(new Background(new BackgroundFill(Color.web(Main.THEME_BG_COLOR), CornerRadii.EMPTY, Insets.EMPTY)));
        
        HBox topBar = new HBox(20);
        topBar.setPadding(new Insets(15, 30, 15, 30));
        topBar.setAlignment(Pos.CENTER_LEFT);
        
        Button btnMenu = new Button("◄ Main Menu");
        btnMenu.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        btnMenu.setStyle("-fx-background-color: #c0392b; -fx-text-fill: white; -fx-background-radius: 5; -fx-padding: 8 16;");
        btnMenu.setOnAction(e -> app.showMainMenu());
        
        infoLabel = new Label("Puzzles Solved: " + PuzzleLibrary.getSolvedCount() + "/" + PuzzleLibrary.getPuzzles().size());
        infoLabel.setTextFill(Color.web("#f0d9b5"));
        infoLabel.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        
        topBar.getChildren().addAll(btnMenu, spacer, infoLabel);
        topBar.setStyle("-fx-border-color: #3b3b4f; -fx-border-width: 0 0 2 0;");
        root.setTop(topBar);

        // Center Container for the board
        VBox centerBox = new VBox();
        centerBox.setAlignment(Pos.CENTER);
        
        boardGrid = new GridPane();
        boardGrid.setAlignment(Pos.CENTER);
        boardGrid.setStyle("-fx-border-color: #555; -fx-border-width: 4; -fx-border-radius: 4; -fx-background-radius: 4;");
        centerBox.getChildren().add(boardGrid);
        
        root.setCenter(centerBox);

        // Right side Menu
        VBox rightSide = new VBox(15);
        rightSide.setPadding(new Insets(25));
        rightSide.setPrefWidth(350);
        rightSide.setStyle("-fx-background-color: #2a2a3e; -fx-border-color: #3b3b4f; -fx-border-width: 0 0 0 2;");
        
        Label titleLbl = new Label("Puzzle Library");
        titleLbl.setTextFill(Color.WHITE);
        titleLbl.setFont(Font.font("Segoe UI", FontWeight.BOLD, 28));
        
        puzzleListView = new ListView<>();
        puzzleListView.setStyle("-fx-background-color: #1e1e2e; -fx-control-inner-background: #1e1e2e; -fx-border-color: #4a4a6a; -fx-border-radius: 5;");
        puzzleListView.setCellFactory(lv -> new ListCell<String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle("-fx-background-color: #1e1e2e;");
                } else {
                    setText(item);
                    setTextFill(Color.WHITE);
                    setFont(Font.font("Segoe UI", 16));
                    
                    if (item.contains("[🔒]")) {
                        setTextFill(Color.web("#555555"));
                    } else if (item.contains("[✓]")) {
                        setTextFill(Color.web("#80d874"));
                    }
                    
                    if (isSelected()) {
                        setStyle("-fx-background-color: #3b3b4f; -fx-padding: 10; -fx-border-width: 0 0 1 0; -fx-border-color: #2a2a3e;");
                    } else {
                        setStyle("-fx-background-color: #1e1e2e; -fx-padding: 10; -fx-border-width: 0 0 1 0; -fx-border-color: #2a2a3e;");
                    }
                }
            }
        });

        refreshList();
        
        puzzleListView.setOnMouseClicked(e -> {
            int idx = puzzleListView.getSelectionModel().getSelectedIndex();
            if (idx >= 0) {
                if (PuzzleLibrary.isUnlocked(idx)) {
                    loadPuzzle(PuzzleLibrary.getPuzzles().get(idx));
                } else {
                    feedbackLabel.setTextFill(Color.web("#e74c3c"));
                    feedbackLabel.setText("This puzzle is locked! Solve the previous puzzle first.");
                }
                puzzleListView.refresh();
            }
        });
        
        VBox.setVgrow(puzzleListView, Priority.ALWAYS);
        
        VBox puzzleControlsBox = new VBox(15);
        puzzleControlsBox.setAlignment(Pos.CENTER);
        puzzleControlsBox.setStyle("-fx-background-color: #1e1e2e; -fx-padding: 20; -fx-border-radius: 10; -fx-background-radius: 10;");

        feedbackLabel = new Label("Select a puzzle to begin.");
        feedbackLabel.setTextFill(Color.web("#f0d9b5"));
        feedbackLabel.setFont(Font.font("Segoe UI", 18));
        feedbackLabel.setWrapText(true);
        feedbackLabel.setMinHeight(50);
        feedbackLabel.setAlignment(Pos.CENTER);
        
        btnHint = new Button("View Hint");
        btnHint.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        btnHint.setStyle("-fx-background-color: #e67e22; -fx-text-fill: white; -fx-background-radius: 5; -fx-padding: 10 20;");
        btnHint.setMaxWidth(Double.MAX_VALUE);
        btnHint.setOnAction(e -> triggerHint());
        
        btnRestart = new Button("Restart Puzzle");
        btnRestart.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        btnRestart.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-background-radius: 5; -fx-padding: 10 20;");
        btnRestart.setMaxWidth(Double.MAX_VALUE);
        btnRestart.setOnAction(e -> {
           if(currentPuzzle != null) loadPuzzle(currentPuzzle); 
        });
        
        btnNext = new Button("Next Puzzle ►");
        btnNext.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        btnNext.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-background-radius: 5; -fx-padding: 10 20;");
        btnNext.setMaxWidth(Double.MAX_VALUE);
        btnNext.setVisible(false);
        btnNext.setManaged(false);
        btnNext.setOnAction(e -> {
            int currIdx = PuzzleLibrary.getPuzzles().indexOf(currentPuzzle);
            if (currIdx >= 0 && currIdx + 1 < PuzzleLibrary.getPuzzles().size()) {
                puzzleListView.getSelectionModel().select(currIdx + 1);
                loadPuzzle(PuzzleLibrary.getPuzzles().get(currIdx + 1));
            }
        });

        puzzleControlsBox.getChildren().addAll(feedbackLabel, btnHint, btnRestart, btnNext);
        rightSide.getChildren().addAll(titleLbl, puzzleListView, puzzleControlsBox);
        root.setRight(rightSide);

        scene = new Scene(root, Main.WINDOW_WIDTH, Main.WINDOW_HEIGHT);
    }
    
    private void refreshList() {
        int selected = puzzleListView.getSelectionModel().getSelectedIndex();
        puzzleListView.getItems().clear();
        for (int i = 0; i < PuzzleLibrary.getPuzzles().size(); i++) {
            Puzzle p = PuzzleLibrary.getPuzzles().get(i);
            if (!PuzzleLibrary.isUnlocked(i)) {
                puzzleListView.getItems().add("[🔒] Locked (" + p.getDifficulty() + ")");
            } else {
                puzzleListView.getItems().add((p.isSolved() ? "[✓] " : "[ ] ") + p.getTitle() + " (" + p.getDifficulty() + ")");
            }
        }
        if (selected >= 0) puzzleListView.getSelectionModel().select(selected);
    }

    private void loadPuzzle(Puzzle puzzle) {
        this.currentPuzzle = puzzle;
        this.solutionIndex = 0;
        this.puzzleBoard = new Board();
        this.puzzleBoard.setupFromFEN(puzzle.getFen());
        
        String[] parts = puzzle.getFen().split(" ");
        if (parts.length > 1) {
            isWhiteTurn = parts[1].equals("w");
        } else {
            isWhiteTurn = true; // fallback
        }
        
        this.feedbackLabel.setTextFill(Color.web("#f0d9b5"));
        this.feedbackLabel.setText("Find the Solution:\n" + puzzle.getDescription());
        
        if (btnNext != null) {
            btnNext.setVisible(false);
            btnNext.setManaged(false);
            btnRestart.setVisible(true);
            btnRestart.setManaged(true);
            btnHint.setVisible(true);
            btnHint.setManaged(true);
        }
        
        selectedRow = -1; selectedCol = -1; legalMovesForSelected = null;
        drawBoard(Color.TRANSPARENT);
    }

    private void drawBoard(Color flashColor) {
        boardGrid.getChildren().clear();
        if (puzzleBoard == null) return;
        
        String theme = SettingsManager.getInstance().getBoardTheme();
        Color darkCol = theme.equals("Green") ? Color.web("#739552") : 
                        theme.equals("Blue") ? Color.web("#4B7399") : Color.web("#b58863");
        Color lightCol = Color.web("#f0d9b5");

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                boolean isLight = (row + col) % 2 == 0;
                StackPane square = new StackPane();
                square.setPrefSize(78, 78);
                square.setBackground(new Background(new BackgroundFill(isLight ? lightCol : darkCol, CornerRadii.EMPTY, Insets.EMPTY)));

                if (flashColor != Color.TRANSPARENT) {
                    square.setStyle("-fx-background-color: " + toHexString(flashColor) + ";");
                }

                if (row == selectedRow && col == selectedCol) {
                    square.setStyle("-fx-background-color: rgba(255, 255, 0, 0.6);");
                }

                Piece p = puzzleBoard.getPiece(row, col);
                if (p != null) {
                    Label lblPiece = new Label(getChessSymbol(p));
                    lblPiece.setFont(Font.font(55));
                    lblPiece.setTextFill(p.isWhite() ? Color.WHITE : Color.BLACK);
                    if (!p.isWhite()) {
                        lblPiece.setStyle("-fx-effect: dropshadow(three-pass-box, white, 2, 0.5, 0, 0);");
                    }
                    square.getChildren().add(lblPiece);
                }

                if (legalMovesForSelected != null) {
                    for (Move m : legalMovesForSelected) {
                        if (m.endRow == row && m.endCol == col) {
                            Circle circle = new Circle(12, Color.web("#80d874"));
                            if (p != null) {
                                circle.setRadius(35);
                                circle.setFill(Color.TRANSPARENT);
                                circle.setStroke(Color.web("#80d874"));
                                circle.setStrokeWidth(5);
                            }
                            square.getChildren().add(circle);
                        }
                    }
                }

                int finalRow = row;
                int finalCol = col;
                square.setOnMouseClicked(e -> handleSquareClick(finalRow, finalCol));

                boardGrid.add(square, col, row);
            }
        }
    }
    
    private void handleSquareClick(int row, int col) {
        if (currentPuzzle == null) return;

        Piece p = puzzleBoard.getPiece(row, col);

        if (selectedRow != -1 && legalMovesForSelected != null) {
            for (Move m : legalMovesForSelected) {
                if (m.endRow == row && m.endCol == col) {
                    verifyMove(m);
                    return;
                }
            }
        }

        if (p != null && p.isWhite() == isWhiteTurn) {
            selectedRow = row;
            selectedCol = col;
            List<Move> allLegal = MoveGenerator.getLegalMoves(puzzleBoard, isWhiteTurn);
            legalMovesForSelected = new java.util.ArrayList<>();
            for (Move m : allLegal) {
                if (m.startRow == row && m.startCol == col) {
                    legalMovesForSelected.add(m);
                }
            }
        } else {
            selectedRow = -1; selectedCol = -1; legalMovesForSelected = null;
        }
        drawBoard(Color.TRANSPARENT);
    }
    
    private void verifyMove(Move m) {
        if (solutionIndex >= currentPuzzle.getSolutionMoves().size()) return;
        
        String playedNotation = m.getAlgebraicNotation();
        String expectedNotation = currentPuzzle.getSolutionMoves().get(solutionIndex);
        
        MoveGenerator.executeMove(puzzleBoard, m);
        selectedRow = -1; selectedCol = -1; legalMovesForSelected = null;
        
        String cleanPlayed = playedNotation.replaceAll("[+#x=]", "");
        String cleanExpected = expectedNotation.replaceAll("[+#x=]", "");
        
        if (cleanPlayed.equals(cleanExpected)) {
            
            SoundManager.playMoveSound();
            flashBoard(Color.web("rgba(128, 216, 116, 0.6)"));
            solutionIndex++;
            feedbackLabel.setTextFill(Color.web("#80d874"));
            feedbackLabel.setText("Excellent! Correct move.");
            
            if (solutionIndex >= currentPuzzle.getSolutionMoves().size()) {
                currentPuzzle.setSolved(true);
                PuzzleLibrary.saveProgress();
                feedbackLabel.setTextFill(Color.web("#80d874"));
                feedbackLabel.setText("Checkmate! Puzzle Solved!");
                infoLabel.setText("Puzzles Solved: " + PuzzleLibrary.getSolvedCount() + "/" + PuzzleLibrary.getPuzzles().size());
                SoundManager.playWinSound();
                refreshList();
                
                btnHint.setVisible(false);
                btnHint.setManaged(false);
                btnRestart.setVisible(false);
                btnRestart.setManaged(false);
                
                int currIdx = PuzzleLibrary.getPuzzles().indexOf(currentPuzzle);
                if (currIdx >= 0 && currIdx + 1 < PuzzleLibrary.getPuzzles().size()) {
                    btnNext.setVisible(true);
                    btnNext.setManaged(true);
                }
            } else {
                isWhiteTurn = !isWhiteTurn;
                playOpponentForcedMove();
            }
        } else {
            SoundManager.playCheckSound(); 
            flashBoard(Color.web("rgba(231, 76, 60, 0.6)"));
            feedbackLabel.setTextFill(Color.web("#e74c3c"));
            feedbackLabel.setText("Incorrect Move. Restarting...");
            
            PauseTransition pause = new PauseTransition(Duration.seconds(1));
            pause.setOnFinished(e -> loadPuzzle(currentPuzzle));
            pause.play();
        }
    }
    
    private void playOpponentForcedMove() {
        String expectedOpponentMove = currentPuzzle.getSolutionMoves().get(solutionIndex);
        List<Move> opponentMoves = MoveGenerator.getLegalMoves(puzzleBoard, isWhiteTurn);
        
        String cleanExpected = expectedOpponentMove.replaceAll("[+#x=]", "");
        
        Move autoMove = null;
        for (Move move : opponentMoves) {
            String notation = move.getAlgebraicNotation();
            String cleanPlayed = notation.replaceAll("[+#x=]", "");
            if (cleanPlayed.equals(cleanExpected)) {
                autoMove = move;
                break;
            }
        }
        
        if (autoMove != null) {
            Move autoMoveFinal = autoMove;
            PauseTransition pause = new PauseTransition(Duration.seconds(1));
            pause.setOnFinished(e -> {
                MoveGenerator.executeMove(puzzleBoard, autoMoveFinal);
                SoundManager.playMoveSound();
                solutionIndex++;
                isWhiteTurn = !isWhiteTurn;
                drawBoard(Color.TRANSPARENT);
                feedbackLabel.setTextFill(Color.WHITE);
                feedbackLabel.setText("Opponent played " + autoMoveFinal.getAlgebraicNotation() + ".");
            });
            pause.play();
        }
    }

    private void flashBoard(Color c) {
        drawBoard(c);
        PauseTransition pause = new PauseTransition(Duration.millis(400));
        pause.setOnFinished(e -> drawBoard(Color.TRANSPARENT));
        pause.play();
    }
    
    private void triggerHint() {
        if (currentPuzzle == null) return;
        if (solutionIndex >= currentPuzzle.getSolutionMoves().size()) return;
        
        String nextMove = currentPuzzle.getSolutionMoves().get(solutionIndex);
        feedbackLabel.setTextFill(Color.web("#e67e22"));
        feedbackLabel.setText("Hint: The best move is " + nextMove);
    }
    
    private String toHexString(Color color) {
        return String.format("#%02X%02X%02X%02X",
                (int) (color.getRed() * 255),
                (int) (color.getGreen() * 255),
                (int) (color.getBlue() * 255),
                (int) (color.getOpacity() * 255));
    }

    private String getChessSymbol(Piece p) {
        if (p instanceof King) return p.isWhite() ? "♔" : "♚";
        if (p instanceof Queen) return p.isWhite() ? "♕" : "♛";
        if (p instanceof Rook) return p.isWhite() ? "♖" : "♜";
        if (p instanceof Bishop) return p.isWhite() ? "♗" : "♝";
        if (p instanceof Knight) return p.isWhite() ? "♘" : "♞";
        if (p instanceof Pawn) return p.isWhite() ? "♙" : "♟";
        return "";
    }

    public Scene getScene() {
        return scene;
    }
}
