package backend.dto;

public class UnlockedLevelDTO {
    private int levelId;
    private String levelName;
    private int starsEarned;
    private boolean unlocked;

    public UnlockedLevelDTO() {}

    public UnlockedLevelDTO(int levelId, String levelName, int starsEarned, boolean unlocked) {
        this.levelId = levelId;
        this.levelName = levelName;
        this.starsEarned = starsEarned;
        this.unlocked = unlocked;
    }

    // Getters and Setters
    public int getLevelId() { return levelId; }
    public void setLevelId(int levelId) { this.levelId = levelId; }

    public String getLevelName() { return levelName; }
    public void setLevelName(String levelName) { this.levelName = levelName; }

    public int getStarsEarned() { return starsEarned; }
    public void setStarsEarned(int starsEarned) { this.starsEarned = starsEarned; }

    public boolean isUnlocked() { return unlocked; }
    public void setUnlocked(boolean unlocked) { this.unlocked = unlocked; }
}
