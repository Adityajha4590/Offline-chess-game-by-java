package engine;

import pieces.King;
import pieces.Piece;
import java.util.ArrayList;
import java.util.List;

public class MoveGenerator {
    
    /**
     * Gets all legal moves for a given color.
     */
    public static List<Move> getLegalMoves(Board board, boolean isWhite) {
        List<Move> pseudoLegalMoves = getPseudoLegalMoves(board, isWhite);
        List<Move> legalMoves = new ArrayList<>();
        
        for (Move move : pseudoLegalMoves) {
            Board clonedBoard = board.cloneBoard();
            executeMove(clonedBoard, move);
            
            if (!isKingInCheck(clonedBoard, isWhite)) {
                // Additional validation for castling to ensure passing through check is illegal
                if (move.isCastling) {
                    boolean validCastling = true;
                    int direction = move.endCol > move.startCol ? 1 : -1;
                    int passThroughCol = move.startCol + direction;
                    
                    // Check if starting square or pass-through square is under attack
                    if (isKingInCheck(board, isWhite) || isSquareAttacked(board, move.startRow, passThroughCol, !isWhite)) {
                        validCastling = false;
                    }
                    if (validCastling) {
                        legalMoves.add(move);
                    }
                } else {
                    legalMoves.add(move);
                }
            }
        }
        return legalMoves;
    }
    
    /**
     * Internal method to execute a move on a board (useful for simulations and GameState)
     */
    public static void executeMove(Board board, Move move) {
        // Handle En Passant capture
        if (move.isEnPassant) {
            board.setPiece(move.startRow, move.endCol, null); // Remove captured pawn
        }
        
        // Handle Castling (move rook)
        if (move.isCastling) {
            int rookStartCol = move.endCol == 6 ? 7 : 0;
            int rookEndCol = move.endCol == 6 ? 5 : 3;
            Piece rook = board.getPiece(move.startRow, rookStartCol);
            board.setPiece(move.startRow, rookEndCol, rook);
            board.setPiece(move.startRow, rookStartCol, null);
            if (rook != null) rook.setHasMoved(true);
        }
        
        // Move the main piece
        Piece movedPiece = move.promotionPiece != null ? move.promotionPiece : move.movedPiece;
        board.setPiece(move.endRow, move.endCol, movedPiece);
        board.setPiece(move.startRow, move.startCol, null);
        
        movedPiece.setHasMoved(true);
        
        // Add to history
        board.addMoveToHistory(move);
    }
    
    /**
     * Generates all pseudo-legal moves unconditionally.
     */
    public static List<Move> getPseudoLegalMoves(Board board, boolean isWhite) {
        List<Move> moves = new ArrayList<>();
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Piece p = board.getPiece(r, c);
                if (p != null && p.isWhite() == isWhite) {
                    moves.addAll(p.generatePseudoLegalMoves(board, r, c));
                }
            }
        }
        return moves;
    }
    
    /**
     * Checks if the king of the given color is currently in check.
     */
    public static boolean isKingInCheck(Board board, boolean isWhite) {
        int[] kingPos = board.findKing(isWhite);
        if (kingPos == null) return false; // Should theoretically never happen
        
        return isSquareAttacked(board, kingPos[0], kingPos[1], !isWhite);
    }
    
    /**
     * Checks if a specific square is under attack by the opponent pieces.
     */
    public static boolean isSquareAttacked(Board board, int row, int col, boolean attackingColorWhite) {
        List<Move> opponentMoves = getPseudoLegalMoves(board, attackingColorWhite);
        for (Move m : opponentMoves) {
            if (m.endRow == row && m.endCol == col) {
                return true;
            }
        }
        return false;
    }
}
