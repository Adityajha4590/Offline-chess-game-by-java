package pieces;

import engine.Board;
import engine.Move;
import java.util.ArrayList;
import java.util.List;

public class Knight extends Piece {
    private static final long serialVersionUID = 1L;

    private static final int[][] MOVES = {
        {-2, -1}, {-2, 1}, {-1, -2}, {-1, 2},
        {1, -2}, {1, 2}, {2, -1}, {2, 1}
    };

    public Knight(boolean isWhite) {
        super(isWhite);
    }

    @Override
    public char getLetter() {
        return 'N';
    }

    @Override
    public List<Move> generatePseudoLegalMoves(Board board, int row, int col) {
        List<Move> moves = new ArrayList<>();
        
        for (int[] move : MOVES) {
            int newRow = row + move[0];
            int newCol = col + move[1];
            
            if (isWithinBoundsAndNotOwnPiece(board, newRow, newCol)) {
                moves.add(new Move(row, col, newRow, newCol, this, board.getPiece(newRow, newCol)));
            }
        }
        
        return moves;
    }
    
    @Override
    public Piece clonePiece() {
        Knight clone = new Knight(isWhite);
        clone.setHasMoved(hasMoved);
        return clone;
    }
}
