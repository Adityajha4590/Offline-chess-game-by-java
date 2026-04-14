import puzzle.PuzzleLibrary;
import puzzle.Puzzle;
import engine.Board;
import engine.Move;
import engine.MoveGenerator;
import java.util.List;

public class TestPuzzles {
    public static void main(String[] args) {
        System.out.println("Testing puzzles...");
        boolean allGood = true;
        for (Puzzle p : PuzzleLibrary.getPuzzles()) {
            Board board = new Board();
            board.setupFromFEN(p.getFen());
            String[] parts = p.getFen().split(" ");
            boolean isWhiteTurn = parts.length > 1 ? parts[1].equals("w") : true;
            
            for (String expectedMove : p.getSolutionMoves()) {
                List<Move> legalMoves = MoveGenerator.getLegalMoves(board, isWhiteTurn);
                Move found = null;
                for (Move m : legalMoves) {
                    String notation = m.getAlgebraicNotation();
                    if (notation.equals(expectedMove) || notation.replaceAll("[+#]", "").equals(expectedMove.replaceAll("[+#]", ""))) {
                        found = m;
                        break;
                    }
                }
                if (found == null) {
                    System.out.println("FAILURE in puzzle: " + p.getTitle() + " - Could not find move: " + expectedMove);
                    allGood = false;
                    break;
                } else {
                    MoveGenerator.executeMove(board, found);
                    isWhiteTurn = !isWhiteTurn;
                }
            }
        }
        if (allGood) System.out.println("ALL PUZZLES OK!");
    }
}
