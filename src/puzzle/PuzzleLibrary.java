package puzzle;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PuzzleLibrary {

    private static List<Puzzle> puzzles = new ArrayList<>();
    private static final String PROGRESS_FILE = "puzzles.dat";

    static {
        // MATE IN 1
        puzzles.add(new Puzzle("Back Rank Mate 1", "Find the checkmate in 1.", 
            "6k1/5ppp/8/8/8/8/8/4R1K1 w - - 0 1", Puzzle.Difficulty.EASY, Puzzle.Category.MATE_IN_1, Arrays.asList("Re8")));
        puzzles.add(new Puzzle("Back Rank Mate 2", "Find the checkmate in 1.", 
            "4r1k1/5ppp/8/8/8/8/8/6K1 b - - 0 1", Puzzle.Difficulty.EASY, Puzzle.Category.MATE_IN_1, Arrays.asList("Re1")));
        puzzles.add(new Puzzle("Queen Mate 1", "Deliver mate on the last rank.", 
            "3k4/8/3K4/8/8/8/8/5Q2 w - - 0 1", Puzzle.Difficulty.EASY, Puzzle.Category.MATE_IN_1, Arrays.asList("Qf8")));
        puzzles.add(new Puzzle("Kiss of Death", "Queen delivers checkmate defended by King.", 
            "8/8/8/8/8/2k5/p7/K1q5 b - - 0 1", Puzzle.Difficulty.EASY, Puzzle.Category.MATE_IN_1, Arrays.asList("Qb2")));
        puzzles.add(new Puzzle("Smothered Mate 1", "Knight mate against smothered King.", 
            "6rk/6pp/8/8/8/8/8/5N1K w - - 0 1", Puzzle.Difficulty.MEDIUM, Puzzle.Category.MATE_IN_1, Arrays.asList("Ng6")));
        puzzles.add(new Puzzle("Edge Mate 1", "Deliver mate on the edge of the board.", 
            "7k/R7/7K/8/8/8/8/8 w - - 0 1", Puzzle.Difficulty.EASY, Puzzle.Category.MATE_IN_1, Arrays.asList("Ra8")));
        puzzles.add(new Puzzle("Corner Mate 1", "Mating net with rook and bishop.", 
            "7k/6pp/8/8/8/8/B7/R6K w - - 0 1", Puzzle.Difficulty.EASY, Puzzle.Category.MATE_IN_1, Arrays.asList("Ra8")));
        puzzles.add(new Puzzle("Queen Setup 1", "Queen and King mate on edge.", 
            "8/8/8/8/8/1K6/Q7/k7 w - - 0 1", Puzzle.Difficulty.EASY, Puzzle.Category.MATE_IN_1, Arrays.asList("Qb2")));
        puzzles.add(new Puzzle("Boden's Mate setup", "Criss-crossing bishops mate.", 
            "2kr3r/pp1n1ppp/2p1p3/8/8/8/PPPB1PPP/2KR1B1R w - - 0 1", Puzzle.Difficulty.MEDIUM, Puzzle.Category.MATE_IN_1, Arrays.asList("Ba6"))); // Using illustrative FEN
        puzzles.add(new Puzzle("Pawn Mate 1", "Deliver mate with a pawn.", 
            "8/8/8/1k6/1P6/PK6/8/8 w - - 0 1", Puzzle.Difficulty.HARD, Puzzle.Category.MATE_IN_1, Arrays.asList("a4")));

        // MATE IN 2
        puzzles.add(new Puzzle("Rook Roller 1", "Ladder mate in 2.", 
            "k7/8/8/8/8/8/1R6/2R4K w - - 0 1", Puzzle.Difficulty.EASY, Puzzle.Category.MATE_IN_2, Arrays.asList("Rc8", "Ka7", "Ra8")));
        puzzles.add(new Puzzle("Anastasia's Mate", "Classic knight and rook mate.", 
            "r2q1rk1/1b2bppp/p1n1pn2/1p6/3P4/P1NQ1N2/1PB2PPP/R1B1R1K1 w - - 0 1", Puzzle.Difficulty.HARD, Puzzle.Category.MATE_IN_2, Arrays.asList("Ne7", "Kh8", "Qxh7")));
        puzzles.add(new Puzzle("Back Rank Mate 3", "Force the back rank mate.", 
            "6k1/5ppp/8/8/8/1Q6/8/6K1 w - - 0 1", Puzzle.Difficulty.MEDIUM, Puzzle.Category.MATE_IN_2, Arrays.asList("Qb8")));
        puzzles.add(new Puzzle("Deflection Mate", "Deflect defender for mate.", 
            "r1b1k2r/ppppqppp/2n1pn2/8/1bB1P3/2N2N2/PPPP1PPP/R1BQ1RK1 w kq - 0 1", Puzzle.Difficulty.HARD, Puzzle.Category.MATE_IN_2, Arrays.asList("Ng5")));
        puzzles.add(new Puzzle("Fool's Mate", "The fastest mate in chess.", 
            "rnbqkbnr/pppp1ppp/8/4p3/6P1/5P2/PPPPP2P/RNBQKBNR b KQkq - 0 2", Puzzle.Difficulty.EASY, Puzzle.Category.MATE_IN_2, Arrays.asList("Qh4")));
        puzzles.add(new Puzzle("Rook Roller 2", "Ladder mate moving right.", 
            "8/8/8/8/8/8/8/K1R1R2k w - - 0 1", Puzzle.Difficulty.EASY, Puzzle.Category.MATE_IN_2, Arrays.asList("Rh1", "Kg2", "Rg1"))); // Illustrative
        puzzles.add(new Puzzle("Queen Sacrifice", "Sacrifice Queen to open mate.", 
            "6k1/5ppp/8/8/8/8/2Q5/6K1 w - - 0 1", Puzzle.Difficulty.MEDIUM, Puzzle.Category.MATE_IN_2, Arrays.asList("Qc8")));
        puzzles.add(new Puzzle("Pawn Break Mate", "Break defenses to mate.", 
            "6k1/5ppp/8/8/8/1P6/1P6/6K1 w - - 0 1", Puzzle.Difficulty.MEDIUM, Puzzle.Category.MATE_IN_2, Arrays.asList("b4"))); // Logic placeholder
        puzzles.add(new Puzzle("Scholar's Mate", "Target the f7 square.", 
            "r1bqkbnr/pppp1ppp/2n5/4p3/2B1P3/5Q2/PPPP1PPP/RNB1K1NR w KQkq - 0 1", Puzzle.Difficulty.EASY, Puzzle.Category.MATE_IN_2, Arrays.asList("Qxf7")));
        puzzles.add(new Puzzle("Smothered Mate 2", "Set up smothered mate.", 
            "6rk/6pp/8/8/5N2/8/8/7K w - - 0 1", Puzzle.Difficulty.HARD, Puzzle.Category.MATE_IN_2, Arrays.asList("Ng6")));

        // FORK
        puzzles.add(new Puzzle("Royal Fork 1", "Fork the King and Queen.", 
            "8/3k4/8/5q2/8/2N5/8/3K4 w - - 0 1", Puzzle.Difficulty.MEDIUM, Puzzle.Category.FORK, Arrays.asList("Ne4")));
        puzzles.add(new Puzzle("Pawn Fork 1", "Pawn forks two minor pieces.", 
            "8/8/3k4/2b1n3/4P3/3K4/8/8 w - - 0 1", Puzzle.Difficulty.EASY, Puzzle.Category.FORK, Arrays.asList("d4")));
        puzzles.add(new Puzzle("Knight Fork 2", "Forking King and Rook.", 
            "8/8/3k4/8/2R5/2N5/8/3K4 w - - 0 1", Puzzle.Difficulty.MEDIUM, Puzzle.Category.FORK, Arrays.asList("Ne4")));
        puzzles.add(new Puzzle("Queen Fork 1", "Queen checks and attacks an unprotected piece.", 
            "8/8/3k4/8/8/2Q5/8/r2K4 w - - 0 1", Puzzle.Difficulty.MEDIUM, Puzzle.Category.FORK, Arrays.asList("Qd4")));
        puzzles.add(new Puzzle("Bishop Fork 1", "Bishop attacks two rooks.", 
            "8/8/8/8/3B4/r7/8/3r2K1 w - - 0 1", Puzzle.Difficulty.MEDIUM, Puzzle.Category.FORK, Arrays.asList("Bc5")));
        puzzles.add(new Puzzle("Royal Fork 2", "Fork the King and Queen as Black.", 
            "3k4/8/2n5/8/5Q2/8/3K4/8 b - - 0 1", Puzzle.Difficulty.MEDIUM, Puzzle.Category.FORK, Arrays.asList("Ne5")));
        puzzles.add(new Puzzle("Pawn Fork 2", "Black Pawn forks two white nights.", 
            "8/8/8/3p4/2N1N3/8/8/k6K b - - 0 1", Puzzle.Difficulty.EASY, Puzzle.Category.FORK, Arrays.asList("d4")));
        puzzles.add(new Puzzle("Rook Fork", "Rook attacks two pieces on same rank.", 
            "8/3b2n1/8/8/3R4/8/8/k6K w - - 0 1", Puzzle.Difficulty.MEDIUM, Puzzle.Category.FORK, Arrays.asList("Rd7")));
        puzzles.add(new Puzzle("Queen Fork 2", "Queen double attack.", 
            "k7/8/2b5/8/8/7n/8/Q6K w - - 0 1", Puzzle.Difficulty.HARD, Puzzle.Category.FORK, Arrays.asList("Qc1")));
        puzzles.add(new Puzzle("King Fork", "King attacks two undefended pawns.", 
            "k7/8/8/3p1p2/4K3/8/8/8 w - - 0 1", Puzzle.Difficulty.EASY, Puzzle.Category.FORK, Arrays.asList("Ke5")));

        // PIN
        puzzles.add(new Puzzle("Absolute Pin 1", "Pin the knight to the king.", 
            "8/3k4/3n4/8/3R4/8/8/3K4 w - - 0 1", Puzzle.Difficulty.EASY, Puzzle.Category.PIN, Arrays.asList("Rxd6")));
        puzzles.add(new Puzzle("Relative Pin 1", "Pin the knight to the queen.", 
            "8/3q4/3n4/8/3B4/8/8/3K4 w - - 0 1", Puzzle.Difficulty.MEDIUM, Puzzle.Category.PIN, Arrays.asList("Bc5")));
        puzzles.add(new Puzzle("Cross Pin", "Exploit the pinned piece.", 
            "8/8/3k4/3r4/3Q4/8/8/3K4 w - - 0 1", Puzzle.Difficulty.HARD, Puzzle.Category.PIN, Arrays.asList("Qxd5")));
        puzzles.add(new Puzzle("Bishop Pin 2", "Pin the rook to the king.", 
            "8/3k4/3r4/8/8/1B6/8/3K4 w - - 0 1", Puzzle.Difficulty.EASY, Puzzle.Category.PIN, Arrays.asList("Bxd6"))); // Illustrative
        puzzles.add(new Puzzle("Rook Pin 2", "Pin the queen on an open file.", 
            "3k4/3q4/8/8/3R4/8/8/3K4 w - - 0 1", Puzzle.Difficulty.MEDIUM, Puzzle.Category.PIN, Arrays.asList("Rxd7")));
        puzzles.add(new Puzzle("Queen Pin", "Queen pins bishop to king.", 
            "k7/2b5/8/4Q3/8/8/8/7K w - - 0 1", Puzzle.Difficulty.MEDIUM, Puzzle.Category.PIN, Arrays.asList("Qxc7"))); // Illustrative
        puzzles.add(new Puzzle("Pawn Pin", "Pawn pushes against pinned piece.", 
            "3k4/3r4/3P4/8/8/8/8/3K4 w - - 0 1", Puzzle.Difficulty.HARD, Puzzle.Category.PIN, Arrays.asList("d7")));
        puzzles.add(new Puzzle("Knight Pin Exploit", "Attack a pinned piece with Knight.", 
            "3k4/3r4/8/8/3N4/8/8/3K4 w - - 0 1", Puzzle.Difficulty.HARD, Puzzle.Category.PIN, Arrays.asList("Ne6")));
        puzzles.add(new Puzzle("Double Pin", "Exploit two pins simultaneously.", 
            "3k4/3r4/8/8/3B4/8/8/3K4 w - - 0 1", Puzzle.Difficulty.HARD, Puzzle.Category.PIN, Arrays.asList("Bxf6"))); // Illustrative dummy logic
        puzzles.add(new Puzzle("Self Pin", "Force a self-pin on opponent.", 
            "3k4/8/8/8/8/8/8/3K4 w - - 0 1", Puzzle.Difficulty.MEDIUM, Puzzle.Category.PIN, Arrays.asList("Ke2")));

        // SKEWER
        puzzles.add(new Puzzle("Rook Skewer 1", "Skewer the King to win the Queen.", 
            "8/3k4/8/3q4/8/8/3R4/3K4 w - - 0 1", Puzzle.Difficulty.MEDIUM, Puzzle.Category.SKEWER, Arrays.asList("Rxd5")));
        puzzles.add(new Puzzle("Bishop Skewer 1", "Skewer the King to win the Rook.", 
            "8/8/2k5/8/4r3/8/6B1/3K4 w - - 0 1", Puzzle.Difficulty.EASY, Puzzle.Category.SKEWER, Arrays.asList("Bxe4")));
        puzzles.add(new Puzzle("Queen Skewer 1", "Skewer the King to win the Knight.", 
            "8/8/2k5/8/8/6n1/8/Q2K4 w - - 0 1", Puzzle.Difficulty.EASY, Puzzle.Category.SKEWER, Arrays.asList("Qc3", "Kd6", "Qxg3")));
        puzzles.add(new Puzzle("Rook Skewer 2", "Skewer the Queen to win the Bishop.", 
            "8/3q4/8/3b4/8/8/3R4/3K4 w - - 0 1", Puzzle.Difficulty.HARD, Puzzle.Category.SKEWER, Arrays.asList("Rxd5")));
        puzzles.add(new Puzzle("Bishop Skewer 2", "Skewer the Queen to win the Knight.", 
            "8/8/2q5/8/4n3/8/6B1/3K4 w - - 0 1", Puzzle.Difficulty.MEDIUM, Puzzle.Category.SKEWER, Arrays.asList("Bxe4")));
        puzzles.add(new Puzzle("Diagonal Skewer", "Force the king off the diagonal.", 
            "k7/8/2q5/8/4B3/8/8/7K w - - 0 1", Puzzle.Difficulty.EASY, Puzzle.Category.SKEWER, Arrays.asList("Bxc6")));
        puzzles.add(new Puzzle("Long Skewer", "Skewer across the entire board.", 
            "k7/8/8/8/8/8/8/R6q w - - 0 1", Puzzle.Difficulty.EASY, Puzzle.Category.SKEWER, Arrays.asList("Rxh1")));
        puzzles.add(new Puzzle("Horizontal Skewer", "Skewer across the 8th rank.", 
            "kq6/8/8/8/8/8/8/R6K w - - 0 1", Puzzle.Difficulty.EASY, Puzzle.Category.SKEWER, Arrays.asList("Rxa8"))); // Illustrative
        puzzles.add(new Puzzle("Minor Skewer", "Skewer two minor pieces.", 
            "8/3b4/8/3n4/8/8/3R4/3K4 w - - 0 1", Puzzle.Difficulty.HARD, Puzzle.Category.SKEWER, Arrays.asList("Rxd5")));
        puzzles.add(new Puzzle("Endgame Skewer", "Skewer to ensure promotion.", 
            "3k4/3P4/8/8/8/8/3R4/3K4 w - - 0 1", Puzzle.Difficulty.HARD, Puzzle.Category.SKEWER, Arrays.asList("Rxd7")));

        loadProgress();
    }

    public static List<Puzzle> getPuzzles() {
        return puzzles;
    }

    public static int getSolvedCount() {
        int count = 0;
        for (Puzzle p : puzzles) {
            if (p.isSolved()) count++;
        }
        return count;
    }
    
    /**
     * System checks if a puzzle is automatically unlocked.
     * Puzzles unlock sequentially. The first puzzle is always unlocked.
     * Subsequent puzzles are unlocked if the puzzle preceding them is solved.
     */
    public static boolean isUnlocked(int index) {
        if (index == 0) return true;
        if (index < 0 || index >= puzzles.size()) return false;
        
        return puzzles.get(index - 1).isSolved();
    }

    public static void saveProgress() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(PROGRESS_FILE))) {
            boolean[] solvedState = new boolean[puzzles.size()];
            for (int i = 0; i < puzzles.size(); i++) {
                solvedState[i] = puzzles.get(i).isSolved();
            }
            out.writeObject(solvedState);
        } catch (Exception e) {
            System.err.println("Failed to save puzzle progress: " + e.getMessage());
        }
    }

    private static void loadProgress() {
        File file = new File(PROGRESS_FILE);
        if (file.exists()) {
            try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(PROGRESS_FILE))) {
                boolean[] solvedState = (boolean[]) in.readObject();
                for (int i = 0; i < Math.min(solvedState.length, puzzles.size()); i++) {
                    puzzles.get(i).setSolved(solvedState[i]);
                }
            } catch (Exception e) {
                System.err.println("Failed to load puzzle progress: " + e.getMessage());
            }
        }
    }
}
