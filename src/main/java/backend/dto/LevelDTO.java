package backend.dto;

public class LevelDTO {
    private int levelId;
    private String levelName;
    private String content;
    private String difficulty;
    private int targetWpm;
    private String description;
    private int starsEarned;
    public LevelDTO() {}

    public LevelDTO(int levelId, String levelName, String content, String difficulty, int targetWpm, String description) {
        this.levelId = levelId;
        this.levelName = levelName;
        this.content = content;
        this.difficulty = difficulty;
        this.targetWpm = targetWpm;
        this.description = description;
    }

    // Getters and setters for all fields

    public int getLevelId() { return levelId; }
    public void setLevelId(int levelId) { this.levelId = levelId; }

    public String getLevelName() { return levelName; }
    public void setLevelName(String levelName) { this.levelName = levelName; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }

    public int getTargetWpm() { return targetWpm; }
    public void setTargetWpm(int targetWpm) { this.targetWpm = targetWpm; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getStarsEarned() {
        return starsEarned;
    }

    public void setStarsEarned(int starsEarned) {
        this.starsEarned = starsEarned;
    }

    
}
