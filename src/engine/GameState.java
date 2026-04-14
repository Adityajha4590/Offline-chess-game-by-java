package engine;

import java.io.Serializable;
import java.util.List;

public class GameState implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private Board board;
    private boolean isWhiteTurn;
    
    // Status tracking
    private boolean isGameOver;
    private String gameOverMessage;

    public GameState() {
        board = new Board();
        board.setupStandardBoard();
        isWhiteTurn = true;
        isGameOver = false;
        gameOverMessage = "";
    }
    
    public GameState(Board customBoard, boolean isWhiteTurn) {
        this.board = customBoard;
        this.isWhiteTurn = isWhiteTurn;
        this.isGameOver = false;
        this.gameOverMessage = "";
        checkGameOver();
    }

    public Board getBoard() {
        return board;
    }

    public boolean isWhiteTurn() {
        return isWhiteTurn;
    }

    public boolean isGameOver() {
        return isGameOver;
    }

    public String getGameOverMessage() {
        return gameOverMessage;
    }
    
    public void setWhiteTurn(boolean turn) {
        this.isWhiteTurn = turn;
    }

    /**
     * Validates and executes a move on the current board.
     * Toggles turn and checks for game over conditions.
     */
    public boolean makeMove(Move move) {
        if (isGameOver) return false;
        
        // Ensure move is legal
        List<Move> legalMoves = MoveGenerator.getLegalMoves(board, isWhiteTurn);
        if (!legalMoves.contains(move)) {
            return false;
        }
        
        // Execute move
        MoveGenerator.executeMove(board, move);
        
        // Toggle turn
        isWhiteTurn = !isWhiteTurn;
        
        // Check game state
        checkGameOver();
        
        return true;
    }
    
    public void checkGameOver() {
        List<Move> legalMoves = MoveGenerator.getLegalMoves(board, isWhiteTurn);
        if (legalMoves.isEmpty()) {
            isGameOver = true;
            if (MoveGenerator.isKingInCheck(board, isWhiteTurn)) {
                String winner = isWhiteTurn ? "Black" : "White";
                gameOverMessage = "Checkmate! " + winner + " wins.";
            } else {
                gameOverMessage = "Stalemate! The game is a draw.";
            }
        }
        
        // Check 50-move rule and Threefold repetition (simplified versions)
        if (!isGameOver) {
            checkDrawConditions();
        }
    }
    
    private void checkDrawConditions() {
        // Simplified 50-move rule (just checking total move count here as an example)
        // A true implementation tracks pawn moves and captures
        List<Move> history = board.getMoveHistory();
        if (history.size() >= 100) { // 50 full moves per side basic threshold
            isGameOver = true;
            gameOverMessage = "Draw by 50-move rule";
            return;
        }
        // Threefold repetition would involve hashing the board past states. 
        // Skipped for brevity, but framework is here.
    }
}
