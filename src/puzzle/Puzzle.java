package puzzle;

import java.util.List;

public class Puzzle {
    public enum Difficulty { EASY, MEDIUM, HARD }
    public enum Category { MATE_IN_1, MATE_IN_2, FORK, PIN, SKEWER }
    
    private String title;
    private String description;
    private String fen;
    private Difficulty difficulty;
    private Category category;
    private List<String> solutionMoves; // Algebraic notation e.g., ["e4", "e5"]
    private boolean isSolved;

    public Puzzle(String title, String description, String fen, Difficulty difficulty, Category category, List<String> solutionMoves) {
        this.title = title;
        this.description = description;
        this.fen = fen;
        this.difficulty = difficulty;
        this.category = category;
        this.solutionMoves = solutionMoves;
        this.isSolved = false;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getFen() { return fen; }
    public Difficulty getDifficulty() { return difficulty; }
    public Category getCategory() { return category; }
    public List<String> getSolutionMoves() { return solutionMoves; }
    public boolean isSolved() { return isSolved; }
    public void setSolved(boolean solved) { isSolved = solved; }
}
