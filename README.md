# JavaFX Offline Chess Game

A complete, fully functional, object-oriented offline Chess Game implemented entirely in Java 17 and JavaFX. 
It features a custom-built Chess Engine (minimax AI with alpha-beta pruning), an interactive graphical user interface using pure JavaFX, an integrated Puzzle system, and game serialization mechanisms.

## Project Structure
```
ChessGame/
├── src/
│   ├── main/          (Application Entry Point)
│   ├── engine/        (Core Logic, Board state, AI)
│   ├── pieces/        (OOP Chess Pieces implementations)
│   ├── puzzle/        (Hardcoded library and puzzle models)
│   ├── screens/       (JavaFX GUI Scenes)
│   └── util/          (Serialization, Sound, Settings configuration)
└── README.md
```

## Dependencies
- **JDK 17** or higher
- **JavaFX 17** SDK (or a JDK distribution like BellSoft Liberica or Azul Zulu that includes JavaFX).

## How to Compile & Run

### Using a JDK with bundled JavaFX (Recommended)
If you are using a JDK that includes JavaFX (like Liberica JDK Full), compiling is straightforward:
```bash
# Navigate to the root directory containing 'src'
cd ChessGame

# Compile all classes
javac -d out $(find src -name "*.java")  # On Linux/Mac
dir /s /B src\*.java > sources.txt > javac -d out @sources.txt # On Windows

# Run the game
java -cp out main.Main
```

### Using standard OpenJDK + separate JavaFX SDK
```bash
# Assuming JavaFX SDK is extracted to C:\javafx-sdk-17\lib
javac --module-path "C:\javafx-sdk-17\lib" --add-modules javafx.controls,javafx.fxml -d out $(find src -name "*.java")

# Run
java --module-path "C:\javafx-sdk-17\lib" --add-modules javafx.controls,javafx.fxml -cp out main.Main
```

## Examiner Demo Guide

Follow this step-by-step guide to perfectly showcase the application to your college examiner.

### 1. The Splash Screen & Main Menu
- **Action:** Run the command to start the app.
- **Showcase:** Point out the `SplashScreen` fading elegantly into the `MainMenuScreen`. Explain that you are using JavaFX `FadeTransition` for smooth UX and no external libraries.
- **Talking Point:** Emphasize the dark elegant theme `#1e1e2e` used to give it a premium feel.

### 2. Settings & Serialization
- **Action:** Click "Settings". Switch the board theme to "Blue" or "Green" and piece style to "Unicode". Click "Save & Back".
- **Showcase:** Open the `chess_settings.properties` file in your IDE to prove it generates a physical config file using standard `java.util.Properties`.

### 3. The Custom Chess Engine (Player vs Player)
- **Action:** Click "Play", select "Player vs Player".
- **Showcase:** Show the board. Emphasize that all pieces and board squares are dynamically drawn using `StackPane` and `Label`. You did not use placeholder images.
- **Talking Point:** Check the legal move highlighting (green circles). Drag or click a piece and mention how `MoveGenerator.java` determines pseudo-legal vs legal moves (checking for pins and preventing moves that leave the king in check).

### 4. Special Rules Demonstration
- **Action:** Play a sequence to show **Castling** or **En Passant**. (e.g., move the pawns up, clear the knights/bishops and castle). 
- **Action:** Promote a pawn. Explain that `GameBoardScreen` uses a `ChoiceDialog` to inject a new OOP Piece into the `Board` array.

### 5. Check and Checkmate
- **Action:** Deliver a check. The king's square will turn Red.
- **Showcase:** The system automatically determines stalemate or checkmate by executing moves on a virtual clone of the board inside the engine.

### 6. The AI Opponent
- **Action:** Exit the game, go to "Play" -> "Player vs AI". Set difficulty to "Medium".
- **Showcase:** Make a move. The status will say "AI Thinking..." and the move will execute automatically.
- **Talking Point:** Explain `ChessAI.java`. It runs on a separate background thread (to prevent UI freezing) using the **Minimax Algorithm** with **Alpha-Beta Pruning**. It leverages a hardcoded Piece-Square Evaluation Table for artificial intelligence.

### 7. Game Serialization (Save/Load)
- **Action:** In the middle of the AI game, click "Save Game".
- **Showcase:** Close the app completely. Re-run the app. Click "Resume Game". The board loads exactly as you left it.
- **Talking Point:** Explain that this uses Java's built-in `ObjectOutputStream` implementing `Serializable` on `GameState`, `Board`, and `Piece` classes.

### 8. The Puzzle System
- **Action:** Go to "Puzzles". You will see a list of 20 hardcoded puzzles with checkmarks if solved.
- **Showcase:** Click on "Fool's Mate". Click "Show Hint" to flex the hint logic.
- **Talking Point:** Explain that the puzzle boards are populated dynamically from **FEN strings**, not static arrays, proving the string parsing logic works cleanly.

### 9. Move History / Replay
- **Action:** Go to "Move History". You'll see standard Algebraic Notation (`e4`, `Nf3`).
- **Showcase:** Click "Prev" and "Next" to traverse time.
- **Talking Point:** Explain how the history log holds immutable `Move` objects, allowing the engine to step forward and backwards and recreate previous board states efficiently.

---
**Good luck with your demo!**
