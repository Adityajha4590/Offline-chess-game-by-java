package engine;

import pieces.*;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Board implements Serializable {
    private static final long serialVersionUID = 1L;

    private Piece[][] grid;
    private List<Move> moveHistory;

    public Board() {
        this.grid = new Piece[8][8];
        this.moveHistory = new ArrayList<>();
    }
    
    public void setupStandardBoard() {
        grid = new Piece[8][8];
        moveHistory.clear();
        
        // Black pieces
        grid[0][0] = new Rook(false);
        grid[0][1] = new Knight(false);
        grid[0][2] = new Bishop(false);
        grid[0][3] = new Queen(false);
        grid[0][4] = new King(false);
        grid[0][5] = new Bishop(false);
        grid[0][6] = new Knight(false);
        grid[0][7] = new Rook(false);
        for (int i = 0; i < 8; i++) grid[1][i] = new Pawn(false);
        
        // White pieces
        for (int i = 0; i < 8; i++) grid[6][i] = new Pawn(true);
        grid[7][0] = new Rook(true);
        grid[7][1] = new Knight(true);
        grid[7][2] = new Bishop(true);
        grid[7][3] = new Queen(true);
        grid[7][4] = new King(true);
        grid[7][5] = new Bishop(true);
        grid[7][6] = new Knight(true);
        grid[7][7] = new Rook(true);
    }
    
    public void setupFromFEN(String fen) {
        grid = new Piece[8][8];
        moveHistory.clear();
        String[] parts = fen.split(" ");
        String[] rows = parts[0].split("/");
        
        for (int r = 0; r < 8; r++) {
            int c = 0;
            for (char ch : rows[r].toCharArray()) {
                if (Character.isDigit(ch)) {
                    c += Character.getNumericValue(ch);
                } else {
                    boolean isWhite = Character.isUpperCase(ch);
                    char lowerCh = Character.toLowerCase(ch);
                    Piece p = null;
                    switch (lowerCh) {
                        case 'r': p = new Rook(isWhite); break;
                        case 'n': p = new Knight(isWhite); break;
                        case 'b': p = new Bishop(isWhite); break;
                        case 'q': p = new Queen(isWhite); break;
                        case 'k': p = new King(isWhite); break;
                        case 'p': p = new Pawn(isWhite); break;
                    }
                    grid[r][c] = p;
                    c++;
                }
            }
        }
    }

    public Piece getPiece(int row, int col) {
        if (row < 0 || row > 7 || col < 0 || col > 7) return null;
        return grid[row][col];
    }

    public void setPiece(int row, int col, Piece piece) {
        grid[row][col] = piece;
    }
    
    public Move getLastMove() {
        if (moveHistory.isEmpty()) return null;
        return moveHistory.get(moveHistory.size() - 1);
    }
    
    public void addMoveToHistory(Move move) {
        moveHistory.add(move);
    }
    
    public List<Move> getMoveHistory() {
        return moveHistory;
    }
    
    /**
     * Finds the king of the specified color.
     */
    public int[] findKing(boolean isWhite) {
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Piece p = grid[r][c];
                if (p instanceof King && p.isWhite() == isWhite) {
                    return new int[]{r, c};
                }
            }
        }
        return null;
    }
    
    public Board cloneBoard() {
        Board b = new Board();
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Piece p = grid[r][c];
                if (p != null) {
                    b.setPiece(r, c, p.clonePiece());
                }
            }
        }
        // Shadow copy moves since they are immutable
        b.moveHistory.addAll(this.moveHistory);
        return b;
    }
}
