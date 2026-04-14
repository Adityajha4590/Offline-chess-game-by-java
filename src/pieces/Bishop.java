package pieces;

import engine.Board;
import engine.Move;
import java.util.ArrayList;
import java.util.List;

public class Bishop extends Piece {
    private static final long serialVersionUID = 1L;

    // Diagonals
    private static final int[][] DIRECTIONS = {{-1, -1}, {-1, 1}, {1, -1}, {1, 1}};

    public Bishop(boolean isWhite) {
        super(isWhite);
    }

    @Override
    public char getLetter() {
        return 'B';
    }

    @Override
    public List<Move> generatePseudoLegalMoves(Board board, int row, int col) {
        List<Move> moves = new ArrayList<>();
        
        for (int[] dir : DIRECTIONS) {
            int newRow = row + dir[0];
            int newCol = col + dir[1];
            
            while (newRow >= 0 && newRow < 8 && newCol >= 0 && newCol < 8) {
                Piece target = board.getPiece(newRow, newCol);
                if (target == null) {
                    moves.add(new Move(row, col, newRow, newCol, this, null));
                } else {
                    if (target.isWhite() != this.isWhite()) {
                        moves.add(new Move(row, col, newRow, newCol, this, target));
                    }
                    break; // Blocked by piece
                }
                newRow += dir[0];
                newCol += dir[1];
            }
        }
        
        return moves;
    }
    
    @Override
    public Piece clonePiece() {
        Bishop clone = new Bishop(isWhite);
        clone.setHasMoved(hasMoved);
        return clone;
    }
}
