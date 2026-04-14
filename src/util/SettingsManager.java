package util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * SettingsManager handles loading and saving persistent user preferences
 * to a local properties file.
 */
public class SettingsManager {
    
    private static final String SETTINGS_FILE = "chess_settings.properties";
    private static SettingsManager instance;
    private Properties properties;

    // Default configuration values
    public static final String DEFAULT_THEME = "Classic"; // Classic, Green, Blue
    public static final String DEFAULT_PIECE_STYLE = "Drawn"; // Unicode or Drawn
    public static final boolean DEFAULT_SOUND = true;
    public static final int DEFAULT_TIMER_MINS = 10;
    
    private SettingsManager() {
        properties = new Properties();
    }
    
    public static SettingsManager getInstance() {
        if (instance == null) {
            instance = new SettingsManager();
        }
        return instance;
    }
    
    public void loadSettings() {
        File file = new File(SETTINGS_FILE);
        if (file.exists()) {
            try (FileInputStream in = new FileInputStream(file)) {
                properties.load(in);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            // Apply defaults
            properties.setProperty("boardTheme", DEFAULT_THEME);
            properties.setProperty("pieceStyle", DEFAULT_PIECE_STYLE);
            properties.setProperty("soundEnabled", String.valueOf(DEFAULT_SOUND));
            properties.setProperty("timerMins", String.valueOf(DEFAULT_TIMER_MINS));
            saveSettings();
        }
    }
    
    public void saveSettings() {
        try (FileOutputStream out = new FileOutputStream(SETTINGS_FILE)) {
            properties.store(out, "Automated Chess Game Settings");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    public String getBoardTheme() {
        return properties.getProperty("boardTheme", DEFAULT_THEME);
    }
    
    public void setBoardTheme(String theme) {
        properties.setProperty("boardTheme", theme);
    }

    public String getPieceStyle() {
        return properties.getProperty("pieceStyle", DEFAULT_PIECE_STYLE);
    }

    public void setPieceStyle(String style) {
        properties.setProperty("pieceStyle", style);
    }
    
    public boolean isSoundEnabled() {
        return Boolean.parseBoolean(properties.getProperty("soundEnabled", String.valueOf(DEFAULT_SOUND)));
    }
    
    public void setSoundEnabled(boolean enabled) {
        properties.setProperty("soundEnabled", String.valueOf(enabled));
    }
    
    public int getTimerMins() {
        try {
            return Integer.parseInt(properties.getProperty("timerMins", String.valueOf(DEFAULT_TIMER_MINS)));
        } catch (NumberFormatException e) {
            return DEFAULT_TIMER_MINS;
        }
    }
    
    public void setTimerMins(int mins) {
        properties.setProperty("timerMins", String.valueOf(mins));
    }
}
