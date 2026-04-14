package pieces;

import engine.Board;
import engine.Move;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Abstract base class for all Chess Pieces.
 * Implements Serializable to allow game saving.
 */
public abstract class Piece implements Serializable {
    private static final long serialVersionUID = 1L;
    
    protected final boolean isWhite;
    protected boolean hasMoved;
    
    public Piece(boolean isWhite) {
        this.isWhite = isWhite;
        this.hasMoved = false;
    }
    
    public boolean isWhite() {
        return isWhite;
    }
    
    public boolean hasMoved() {
        return hasMoved;
    }
    
    public void setHasMoved(boolean hasMoved) {
        this.hasMoved = hasMoved;
    }

    /**
     * Gets the character denoting the piece ('K', 'Q', 'R', 'B', 'N', 'P').
     */
    public abstract char getLetter();
    
    /**
     * Returns a list of pseudo-legal moves for this piece from the given position.
     * Overridden by each specific piece type.
     */
    public abstract List<Move> generatePseudoLegalMoves(Board board, int row, int col);
    
    /**
     * Helper to check if a target square is valid for moving.
     * Checks boundaries and prevents capturing won pieces.
     */
    public boolean isWithinBoundsAndNotOwnPiece(Board board, int row, int col) {
        if (row < 0 || row > 7 || col < 0 || col > 7) {
            return false;
        }
        Piece target = board.getPiece(row, col);
        return target == null || target.isWhite() != this.isWhite();
    }
    
    public abstract Piece clonePiece();
}
