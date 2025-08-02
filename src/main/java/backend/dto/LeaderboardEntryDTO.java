package backend.dto;

public class LeaderboardEntryDTO {
    public String username;
    public int levelId;
    public int wpm;
    public double accuracy;
    public int stars;
    public int highScore;

    public LeaderboardEntryDTO() {}

    public LeaderboardEntryDTO(String username, int levelId, int wpm, double accuracy, int stars, int highScore) {
        this.username = username;
        this.levelId = levelId;
        this.wpm = wpm;
        this.accuracy = accuracy;
        this.stars = stars;
        this.highScore = highScore;
    }

    // Getters if needed for JSF

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getLevelId() {
        return levelId;
    }

    public void setLevelId(int levelId) {
        this.levelId = levelId;
    }

    public int getWpm() {
        return wpm;
    }

    public void setWpm(int wpm) {
        this.wpm = wpm;
    }

    public double getAccuracy() {
        return accuracy;
    }

    public void setAccuracy(double accuracy) {
        this.accuracy = accuracy;
    }

    public int getStars() {
        return stars;
    }

    public void setStars(int stars) {
        this.stars = stars;
    }

    public int getHighScore() {
        return highScore;
    }

    public void setHighScore(int highScore) {
        this.highScore = highScore;
    }
    
}
