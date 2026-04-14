package engine;

import pieces.Piece;

/**
 * Represents a single move on the chess board.
 */
public class Move {
    public final int startRow;
    public final int startCol;
    public final int endRow;
    public final int endCol;
    
    public final Piece movedPiece;
    public final Piece capturedPiece; // Null if no piece captured
    
    public final boolean isCastling;
    public final boolean isEnPassant;
    public final Piece promotionPiece;

    public Move(int startRow, int startCol, int endRow, int endCol, Piece movedPiece, Piece capturedPiece) {
        this(startRow, startCol, endRow, endCol, movedPiece, capturedPiece, false, false, null);
    }
    
    public Move(int startRow, int startCol, int endRow, int endCol, Piece movedPiece, Piece capturedPiece, 
                boolean isCastling, boolean isEnPassant, Piece promotionPiece) {
        this.startRow = startRow;
        this.startCol = startCol;
        this.endRow = endRow;
        this.endCol = endCol;
        this.movedPiece = movedPiece;
        this.capturedPiece = capturedPiece;
        this.isCastling = isCastling;
        this.isEnPassant = isEnPassant;
        this.promotionPiece = promotionPiece;
    }

    /**
     * Converts column index to standard algebraic notation file (a-h).
     */
    public static char getFileChar(int col) {
        return (char) ('a' + col);
    }

    /**
     * Converts row index to standard algebraic notation rank (1-8).
     * Row 0 is Rank 8, Row 7 is Rank 1.
     */
    public static char getRankChar(int row) {
        return (char) ('8' - row);
    }

    /**
     * Returns the algebraic notation of the move (e.g., "e2e4", "Nf3").
     * A basic implementation.
     */
    public String getAlgebraicNotation() {
        if (isCastling) {
            return endCol == 6 ? "O-O" : "O-O-O";
        }
        
        StringBuilder sb = new StringBuilder();
        if (movedPiece != null && movedPiece.getLetter() != 'P') {
            sb.append(movedPiece.getLetter());
        }
        
        if (capturedPiece != null || isEnPassant) {
            if (movedPiece != null && movedPiece.getLetter() == 'P') {
                sb.append(getFileChar(startCol));
            }
            sb.append('x');
        }
        
        sb.append(getFileChar(endCol));
        sb.append(getRankChar(endRow));
        
        if (promotionPiece != null) {
            sb.append("=").append(promotionPiece.getLetter());
        }
        
        return sb.toString();
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Move)) return false;
        Move other = (Move) obj;
        return startRow == other.startRow && startCol == other.startCol &&
               endRow == other.endRow && endCol == other.endCol &&
               movedPiece == other.movedPiece && (promotionPiece == null ? other.promotionPiece == null : promotionPiece.getClass() == other.promotionPiece.getClass());
    }
}
