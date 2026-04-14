package screens;

import engine.*;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceDialog;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Font;
import main.Main;
import pieces.*;
import util.GameSaver;
import util.SoundManager;
import util.SettingsManager;

import java.util.List;
import java.util.Optional;

public class GameBoardScreen {

    private Main app;
    private Scene scene;
    private GameState gameState;
    
    private boolean isVsAI;
    private ChessAI.Difficulty aiDifficulty;
    private boolean useTimer;
    
    private GridPane boardGrid;
    private int selectedRow = -1;
    private int selectedCol = -1;
    private List<Move> legalMovesForSelected = null;

    private Label whiteTimerLabel;
    private Label blackTimerLabel;
    private Label statusLabel;
    private VBox moveHistoryBox;

    public GameBoardScreen(Main app, boolean isVsAI, String aiDifficultyString, boolean useTimer) {
        this.app = app;
        this.gameState = new GameState();
        this.isVsAI = isVsAI;
        if (isVsAI) {
            this.aiDifficulty = ChessAI.Difficulty.valueOf(aiDifficultyString.toUpperCase());
        }
        this.useTimer = useTimer;
        app.setActiveGame(this.gameState);
        buildScene();
    }
    
    public GameBoardScreen(Main app, GameState savedState) {
        this.app = app;
        this.gameState = savedState;
        this.isVsAI = false; // Could enhance save state to include these, simplified for now
        this.useTimer = false;
        app.setActiveGame(this.gameState);
        buildScene();
    }

    private void buildScene() {
        BorderPane root = new BorderPane();
        root.setBackground(new Background(new BackgroundFill(Color.web(Main.THEME_BG_COLOR), CornerRadii.EMPTY, Insets.EMPTY)));
        
        // Top menu
        HBox topBar = new HBox(20);
        topBar.setPadding(new Insets(10));
        topBar.setAlignment(Pos.CENTER_LEFT);
        Button btnMenu = new Button("Main Menu");
        btnMenu.setOnAction(e -> app.showMainMenu());
        
        Button btnSave = new Button("Save Game");
        btnSave.setOnAction(e -> {
            GameSaver.saveGame(gameState);
            app.showMainMenu();
        });
        
        statusLabel = new Label("White's Turn");
        statusLabel.setTextFill(Color.WHITE);
        statusLabel.setFont(Font.font(20));
        
        topBar.getChildren().addAll(btnMenu, btnSave, statusLabel);
        root.setTop(topBar);

        // Center Board
        boardGrid = new GridPane();
        boardGrid.setAlignment(Pos.CENTER);
        boardGrid.setStyle("-fx-border-color: #555; -fx-border-width: 4;");
        drawBoard();
        root.setCenter(boardGrid);

        // Right side (Timers and move list)
        VBox rightSidebar = new VBox(20);
        rightSidebar.setPadding(new Insets(20));
        rightSidebar.setPrefWidth(250);
        rightSidebar.setBackground(new Background(new BackgroundFill(Color.web("#2a2a3e"), CornerRadii.EMPTY, Insets.EMPTY)));
        
        if (useTimer) {
            int mins = SettingsManager.getInstance().getTimerMins();
            whiteTimerLabel = new Label("White: " + mins + ":00");
            blackTimerLabel = new Label("Black: " + mins + ":00");
            whiteTimerLabel.setTextFill(Color.WHITE); whiteTimerLabel.setFont(Font.font(20));
            blackTimerLabel.setTextFill(Color.WHITE); blackTimerLabel.setFont(Font.font(20));
            rightSidebar.getChildren().addAll(blackTimerLabel, whiteTimerLabel);
        }

        Label historyTitle = new Label("Move History");
        historyTitle.setTextFill(Color.web("#aaa"));
        moveHistoryBox = new VBox(5);
        updateMoveLog();
        rightSidebar.getChildren().addAll(historyTitle, moveHistoryBox);
        
        root.setRight(rightSidebar);

        scene = new Scene(root, Main.WINDOW_WIDTH, Main.WINDOW_HEIGHT);
    }

    private void drawBoard() {
        boardGrid.getChildren().clear();
        String theme = SettingsManager.getInstance().getBoardTheme();
        Color darkCol = theme.equals("Green") ? Color.web("#739552") : 
                        theme.equals("Blue") ? Color.web("#4B7399") : Color.web("#b58863");
        Color lightCol = Color.web("#f0d9b5");

        Board board = gameState.getBoard();
        Move lastMove = board.getLastMove();
        boolean isKingInCheck = MoveGenerator.isKingInCheck(board, gameState.isWhiteTurn());
        int[] kingPos = isKingInCheck ? board.findKing(gameState.isWhiteTurn()) : null;

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                boolean isLight = (row + col) % 2 == 0;
                StackPane square = new StackPane();
                square.setPrefSize(80, 80);
                square.setBackground(new Background(new BackgroundFill(isLight ? lightCol : darkCol, CornerRadii.EMPTY, Insets.EMPTY)));

                // Highlight last move
                if (lastMove != null && ((lastMove.startRow == row && lastMove.startCol == col) || (lastMove.endRow == row && lastMove.endCol == col))) {
                    square.setStyle("-fx-background-color: rgba(255, 255, 0, 0.4);"); 
                }

                // Highlight selected piece
                if (row == selectedRow && col == selectedCol) {
                    square.setStyle("-fx-background-color: rgba(255, 255, 0, 0.6);");
                }

                // King in check red highlight
                if (kingPos != null && kingPos[0] == row && kingPos[1] == col) {
                    square.setStyle("-fx-background-color: rgba(255, 0, 0, 0.7);");
                }

                Piece p = board.getPiece(row, col);
                if (p != null) {
                    Label lblPiece = new Label(getChessSymbol(p));
                    lblPiece.setFont(Font.font(55));
                    lblPiece.setTextFill(p.isWhite() ? Color.WHITE : Color.BLACK);
                    if (!p.isWhite()) {
                        lblPiece.setStyle("-fx-effect: dropshadow(three-pass-box, white, 2, 0.5, 0, 0);");
                    }
                    square.getChildren().add(lblPiece);
                }

                // Legal move indicator
                if (legalMovesForSelected != null) {
                    for (Move m : legalMovesForSelected) {
                        if (m.endRow == row && m.endCol == col) {
                            Circle circle = new Circle(12, Color.web("#80d874"));
                            if (p != null) {
                                circle.setRadius(30);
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
        if (gameState.isGameOver() || (isVsAI && !gameState.isWhiteTurn())) return;

        Board board = gameState.getBoard();
        Piece p = board.getPiece(row, col);

        // If a piece is already selected, check if this is a legal destination
        if (selectedRow != -1 && legalMovesForSelected != null) {
            for (Move m : legalMovesForSelected) {
                if (m.endRow == row && m.endCol == col) {
                    // Promotion check
                    if (m.promotionPiece != null) {
                        m = promptForPromotion(m);
                    }
                    executePlayerMove(m);
                    return;
                }
            }
        }

        // Otherwise, select the piece (if it's our turn)
        if (p != null && p.isWhite() == gameState.isWhiteTurn()) {
            selectedRow = row;
            selectedCol = col;
            List<Move> allLegal = MoveGenerator.getLegalMoves(board, gameState.isWhiteTurn());
            legalMovesForSelected = new java.util.ArrayList<>();
            for (Move m : allLegal) {
                if (m.startRow == row && m.startCol == col) {
                    legalMovesForSelected.add(m);
                }
            }
            SoundManager.playMoveSound();
        } else {
            selectedRow = -1;
            selectedCol = -1;
            legalMovesForSelected = null;
        }
        drawBoard();
    }

    private Move promptForPromotion(Move baseMove) {
        ChoiceDialog<String> dialog = new ChoiceDialog<>("Queen", "Queen", "Rook", "Bishop", "Knight");
        dialog.setTitle("Pawn Promotion");
        dialog.setHeaderText("Choose piece to promote to:");
        Optional<String> result = dialog.showAndWait();
        
        Piece newP = new Queen(baseMove.movedPiece.isWhite());
        if (result.isPresent()) {
            switch(result.get()) {
                case "Rook": newP = new Rook(baseMove.movedPiece.isWhite()); break;
                case "Bishop": newP = new Bishop(baseMove.movedPiece.isWhite()); break;
                case "Knight": newP = new Knight(baseMove.movedPiece.isWhite()); break;
            }
        }
        return new Move(baseMove.startRow, baseMove.startCol, baseMove.endRow, baseMove.endCol, 
            baseMove.movedPiece, baseMove.capturedPiece, false, false, newP);
    }

    private void executePlayerMove(Move move) {
        if (move.capturedPiece != null) SoundManager.playCaptureSound();
        else SoundManager.playMoveSound();

        gameState.makeMove(move);
        selectedRow = -1;
        selectedCol = -1;
        legalMovesForSelected = null;
        
        updateStatus();
        drawBoard();
        
        if (gameState.isGameOver()) {
            gameOver();
        } else if (isVsAI && !gameState.isWhiteTurn()) {
            triggerAIMove();
        }
    }

    private void triggerAIMove() {
        statusLabel.setText("AI Thinking...");
        new Thread(() -> {
            ChessAI ai = new ChessAI();
            long start = System.currentTimeMillis();
            Move aiMove = ai.getBestMove(gameState, aiDifficulty);
            long diff = System.currentTimeMillis() - start;
            // minimum thought delay for aesthetics
            if (diff < 500) {
                try { Thread.sleep(500 - diff); } catch (InterruptedException ignored) {}
            }
            
            Platform.runLater(() -> {
                if (aiMove != null) {
                    if (aiMove.capturedPiece != null) SoundManager.playCaptureSound();
                    else SoundManager.playMoveSound();
                    
                    gameState.makeMove(aiMove);
                    updateStatus();
                    drawBoard();
                    
                    if (gameState.isGameOver()) {
                        gameOver();
                    }
                }
            });
        }).start();
    }

    private void updateStatus() {
        if (gameState.isGameOver()) return;
        statusLabel.setText((gameState.isWhiteTurn() ? "White" : "Black") + "'s Turn");
        if (MoveGenerator.isKingInCheck(gameState.getBoard(), gameState.isWhiteTurn())) {
            SoundManager.playCheckSound();
            statusLabel.setText(statusLabel.getText() + " (CHECK)");
        }
        updateMoveLog();
    }
    
    private void updateMoveLog() {
        moveHistoryBox.getChildren().clear();
        List<Move> history = gameState.getBoard().getMoveHistory();
        int limit = Math.max(0, history.size() - 5);
        for (int i = history.size() - 1; i >= limit; i--) {
            Label l = new Label(history.get(i).getAlgebraicNotation());
            l.setTextFill(Color.web("#ccc"));
            moveHistoryBox.getChildren().add(l);
        }
    }

    private void gameOver() {
        SoundManager.playWinSound();
        app.showGameOver(gameState.getGameOverMessage(), gameState.getBoard().getMoveHistory().size());
    }

    private String getChessSymbol(Piece p) {
        if (SettingsManager.getInstance().getPieceStyle().equals("Unicode")) {
            if (p instanceof King) return p.isWhite() ? "♔" : "♚";
            if (p instanceof Queen) return p.isWhite() ? "♕" : "♛";
            if (p instanceof Rook) return p.isWhite() ? "♖" : "♜";
            if (p instanceof Bishop) return p.isWhite() ? "♗" : "♝";
            if (p instanceof Knight) return p.isWhite() ? "♘" : "♞";
            if (p instanceof Pawn) return p.isWhite() ? "♙" : "♟";
        } else {
            // Drawn simulation using standard ascii mappings in a specialized font, but we use unicodes for simplicity
             if (p instanceof King) return p.isWhite() ? "♔" : "♚";
            if (p instanceof Queen) return p.isWhite() ? "♕" : "♛";
            if (p instanceof Rook) return p.isWhite() ? "♖" : "♜";
            if (p instanceof Bishop) return p.isWhite() ? "♗" : "♝";
            if (p instanceof Knight) return p.isWhite() ? "♘" : "♞";
            if (p instanceof Pawn) return p.isWhite() ? "♙" : "♟";
        }
        return "";
    }

    public Scene getScene() {
        return scene;
    }
}
