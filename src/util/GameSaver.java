package util;

import engine.GameState;
import java.io.*;

public class GameSaver {
    
    private static final String SAVE_FILE = "chess_save.dat";

    public static boolean saveGame(GameState state) {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(SAVE_FILE))) {
            out.writeObject(state);
            return true;
        } catch (IOException e) {
            System.err.println("Error saving game: " + e.getMessage());
            return false;
        }
    }

    public static GameState loadGame() {
        File file = new File(SAVE_FILE);
        if (!file.exists()) return null;
        
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            return (GameState) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading game: " + e.getMessage());
            return null;
        }
    }
}
