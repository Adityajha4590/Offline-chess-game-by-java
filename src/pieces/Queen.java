package pieces;

import engine.Board;
import engine.Move;
import java.util.ArrayList;
import java.util.List;

public class Queen extends Piece {
    private static final long serialVersionUID = 1L;

    private static final int[][] DIRECTIONS = {
        {-1, -1}, {-1, 1}, {1, -1}, {1, 1},
        {-1, 0}, {1, 0}, {0, -1}, {0, 1}
    };

    public Queen(boolean isWhite) {
        super(isWhite);
    }

    @Override
    public char getLetter() {
        return 'Q';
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
                    break;
                }
                newRow += dir[0];
                newCol += dir[1];
            }
        }
        
        return moves;
    }
    
    @Override
    public Piece clonePiece() {
        Queen clone = new Queen(isWhite);
        clone.setHasMoved(hasMoved);
        return clone;
    }
}
