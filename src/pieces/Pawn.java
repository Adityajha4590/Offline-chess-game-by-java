package pieces;

import engine.Board;
import engine.Move;
import java.util.ArrayList;
import java.util.List;

public class Pawn extends Piece {
    private static final long serialVersionUID = 1L;

    public Pawn(boolean isWhite) {
        super(isWhite);
    }

    @Override
    public char getLetter() {
        return 'P'; // Often omitted in algebraic, but kept here for engine
    }

    @Override
    public List<Move> generatePseudoLegalMoves(Board board, int row, int col) {
        List<Move> moves = new ArrayList<>();
        
        int direction = isWhite ? -1 : 1;
        int startRow = isWhite ? 6 : 1;
        int promotionRow = isWhite ? 0 : 7;
        
        // One step forward
        int newRow = row + direction;
        if (newRow >= 0 && newRow <= 7 && board.getPiece(newRow, col) == null) {
            addPawnMoves(moves, row, col, newRow, col, null, promotionRow, board);
            
            // Two steps forward (only if one step is also empty and we are on start row)
            if (row == startRow) {
                int doubleRow = row + 2 * direction;
                if (board.getPiece(doubleRow, col) == null) {
                    moves.add(new Move(row, col, doubleRow, col, this, null));
                }
            }
        }
        
        // Captures
        for (int colOffset : new int[]{-1, 1}) {
            int captureCol = col + colOffset;
            if (captureCol >= 0 && captureCol <= 7 && newRow >= 0 && newRow <= 7) {
                Piece target = board.getPiece(newRow, captureCol);
                if (target != null && target.isWhite() != this.isWhite) {
                    addPawnMoves(moves, row, col, newRow, captureCol, target, promotionRow, board);
                } else if (target == null) {
                    // En passant
                    Move lastMove = board.getLastMove();
                    if (lastMove != null && lastMove.movedPiece instanceof Pawn) {
                        if (lastMove.endRow == row && lastMove.endCol == captureCol) {
                            // Check if last move was a double step
                            if (Math.abs(lastMove.startRow - lastMove.endRow) == 2) {
                                // Captured piece is effectively the pawn next to us
                                Piece epTarget = board.getPiece(row, captureCol);
                                if (epTarget != null && epTarget.isWhite() != this.isWhite()) {
                                    moves.add(new Move(row, col, newRow, captureCol, this, epTarget, false, true, null));
                                }
                            }
                        }
                    }
                }
            }
        }
        
        return moves;
    }
    
    private void addPawnMoves(List<Move> moves, int r1, int c1, int r2, int c2, Piece captured, int promotionRow, Board board) {
        if (r2 == promotionRow) {
            moves.add(new Move(r1, c1, r2, c2, this, captured, false, false, new Queen(isWhite)));
            moves.add(new Move(r1, c1, r2, c2, this, captured, false, false, new Rook(isWhite)));
            moves.add(new Move(r1, c1, r2, c2, this, captured, false, false, new Bishop(isWhite)));
            moves.add(new Move(r1, c1, r2, c2, this, captured, false, false, new Knight(isWhite)));
        } else {
            moves.add(new Move(r1, c1, r2, c2, this, captured));
        }
    }
    
    @Override
    public Piece clonePiece() {
        Pawn clone = new Pawn(isWhite);
        clone.setHasMoved(hasMoved);
        return clone;
    }
}
