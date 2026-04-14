package engine;

import java.util.List;

public class ChessAI {

    public enum Difficulty {
        EASY(2), MEDIUM(3), HARD(4);
        public final int depth;
        Difficulty(int depth) { this.depth = depth; }
    }

    private static final int PAWN_VAL = 100;
    private static final int KNIGHT_VAL = 320;
    private static final int BISHOP_VAL = 330;
    private static final int ROOK_VAL = 500;
    private static final int QUEEN_VAL = 900;
    private static final int KING_VAL = 20000;

    // Simplified piece-square table for Pawns (White perspective)
    private static final int[][] PAWN_PST = {
        {0,  0,  0,  0,  0,  0,  0,  0},
        {50, 50, 50, 50, 50, 50, 50, 50},
        {10, 10, 20, 30, 30, 20, 10, 10},
        {5,  5, 10, 25, 25, 10,  5,  5},
        {0,  0,  0, 20, 20,  0,  0,  0},
        {5, -5,-10,  0,  0,-10, -5,  5},
        {5, 10, 10,-20,-20, 10, 10,  5},
        {0,  0,  0,  0,  0,  0,  0,  0}
    };

    // Simplified piece-square table for Knights
    private static final int[][] KNIGHT_PST = {
        {-50,-40,-30,-30,-30,-30,-40,-50},
        {-40,-20,  0,  0,  0,  0,-20,-40},
        {-30,  0, 10, 15, 15, 10,  0,-30},
        {-30,  5, 15, 20, 20, 15,  5,-30},
        {-30,  0, 15, 20, 20, 15,  0,-30},
        {-30,  5, 10, 15, 15, 10,  5,-30},
        {-40,-20,  0,  5,  5,  0,-20,-40},
        {-50,-40,-30,-30,-30,-30,-40,-50}
    };

    /**
     * Calculates the best move for the given color using Minimax with Alpha-Beta Pruning.
     */
    public Move getBestMove(GameState state, Difficulty difficulty) {
        int depth = difficulty.depth;
        boolean isMaximizing = state.isWhiteTurn();
        
        List<Move> legalMoves = MoveGenerator.getLegalMoves(state.getBoard(), isMaximizing);
        if (legalMoves.isEmpty()) return null;

        Move bestMove = null;
        int bestScore = isMaximizing ? Integer.MIN_VALUE : Integer.MAX_VALUE;

        for (Move move : legalMoves) {
            Board clonedBoard = state.getBoard().cloneBoard();
            MoveGenerator.executeMove(clonedBoard, move);
            
            // Run minimax from perspective of opponent
            int tempScore = minimax(clonedBoard, depth - 1, Integer.MIN_VALUE, Integer.MAX_VALUE, !isMaximizing);
            
            if (isMaximizing) {
                if (tempScore > bestScore) {
                    bestScore = tempScore;
                    bestMove = move;
                }
            } else {
                if (tempScore < bestScore) {
                    bestScore = tempScore;
                    bestMove = move;
                }
            }
        }
        
        // Fallback random move if minimax returns same scores everywhere
        if (bestMove == null && !legalMoves.isEmpty()) {
            bestMove = legalMoves.get(0);
        }
        
        return bestMove;
    }

    private int minimax(Board board, int depth, int alpha, int beta, boolean isMaximizingPlayer) {
        if (depth == 0) {
            return evaluate(board);
        }

        List<Move> legalMoves = MoveGenerator.getLegalMoves(board, isMaximizingPlayer);
        
        if (legalMoves.isEmpty()) {
            if (MoveGenerator.isKingInCheck(board, isMaximizingPlayer)) {
                return isMaximizingPlayer ? -100000 + depth : 100000 - depth; // Checkmate score adjusted for depth
            } else {
                return 0; // Stalemate
            }
        }

        if (isMaximizingPlayer) {
            int maxEval = Integer.MIN_VALUE;
            for (Move move : legalMoves) {
                Board clonedBoard = board.cloneBoard();
                MoveGenerator.executeMove(clonedBoard, move);
                
                int eval = minimax(clonedBoard, depth - 1, alpha, beta, false);
                maxEval = Math.max(maxEval, eval);
                alpha = Math.max(alpha, eval);
                if (beta <= alpha) break; // Alpha-beta pruning
            }
            return maxEval;
        } else {
            int minEval = Integer.MAX_VALUE;
            for (Move move : legalMoves) {
                Board clonedBoard = board.cloneBoard();
                MoveGenerator.executeMove(clonedBoard, move);
                
                int eval = minimax(clonedBoard, depth - 1, alpha, beta, true);
                minEval = Math.min(minEval, eval);
                beta = Math.min(beta, eval);
                if (beta <= alpha) break; // Alpha-beta pruning
            }
            return minEval;
        }
    }

    public int evaluate(Board board) {
        int score = 0;
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                pieces.Piece piece = board.getPiece(row, col);
                if (piece != null) {
                    int pieceValue = getPieceValue(piece);
                    int positionalValue = getPositionalValue(piece, row, col);
                    
                    int totalValue = pieceValue + positionalValue;
                    score += piece.isWhite() ? totalValue : -totalValue;
                }
            }
        }
        return score;
    }

    private int getPieceValue(pieces.Piece piece) {
        if (piece instanceof pieces.Pawn) return PAWN_VAL;
        if (piece instanceof pieces.Knight) return KNIGHT_VAL;
        if (piece instanceof pieces.Bishop) return BISHOP_VAL;
        if (piece instanceof pieces.Rook) return ROOK_VAL;
        if (piece instanceof pieces.Queen) return QUEEN_VAL;
        if (piece instanceof pieces.King) return KING_VAL;
        return 0;
    }

    private int getPositionalValue(pieces.Piece piece, int row, int col) {
        int actualRow = piece.isWhite() ? row : 7 - row; // flip for black
        
        if (piece instanceof pieces.Pawn) {
            return PAWN_PST[actualRow][col];
        } else if (piece instanceof pieces.Knight) {
            return KNIGHT_PST[actualRow][col];
        }
        // Basic valuation for other pieces can be added
        // Prefer center for Bishop and Queen loosely
        if (piece instanceof pieces.Bishop || piece instanceof pieces.Queen) {
             if (row > 1 && row < 6 && col > 1 && col < 6) return 10;
        }
        
        return 0;
    }
}
