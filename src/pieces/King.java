package pieces;

import engine.Board;
import engine.Move;
import java.util.ArrayList;
import java.util.List;

public class King extends Piece {
    private static final long serialVersionUID = 1L;

    private static final int[][] MOVES = {
        {-1, -1}, {-1, 0}, {-1, 1},
        {0, -1},          {0, 1},
        {1, -1},  {1, 0},  {1, 1}
    };

    public King(boolean isWhite) {
        super(isWhite);
    }

    @Override
    public char getLetter() {
        return 'K';
    }

    @Override
    public List<Move> generatePseudoLegalMoves(Board board, int row, int col) {
        List<Move> moves = new ArrayList<>();
        
        // Standard moves
        for (int[] move : MOVES) {
            int newRow = row + move[0];
            int newCol = col + move[1];
            
            if (isWithinBoundsAndNotOwnPiece(board, newRow, newCol)) {
                moves.add(new Move(row, col, newRow, newCol, this, board.getPiece(newRow, newCol)));
            }
        }
        
        // Castling (pseudo-legal generation only checks if squares are empty and pieces haven't moved)
        if (!this.hasMoved) {
            // Kingside
            if (board.getPiece(row, col + 1) == null && board.getPiece(row, col + 2) == null) {
                Piece rook = board.getPiece(row, col + 3);
                if (rook instanceof Rook && !rook.hasMoved() && rook.isWhite() == this.isWhite()) {
                    moves.add(new Move(row, col, row, col + 2, this, null, true, false, null));
                }
            }
            // Queenside
            if (board.getPiece(row, col - 1) == null && board.getPiece(row, col - 2) == null && board.getPiece(row, col - 3) == null) {
                Piece rook = board.getPiece(row, col - 4);
                if (rook instanceof Rook && !rook.hasMoved() && rook.isWhite() == this.isWhite()) {
                    moves.add(new Move(row, col, row, col - 2, this, null, true, false, null));
                }
            }
        }
        
        return moves;
    }
    
    @Override
    public Piece clonePiece() {
        King clone = new King(isWhite);
        clone.setHasMoved(hasMoved);
        return clone;
    }
}
