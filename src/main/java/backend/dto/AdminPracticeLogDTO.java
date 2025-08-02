// backend/dto/AdminPracticeLogDTO.java
package backend.dto;

public class AdminPracticeLogDTO {
    private String username;
    private String email;
    private String levelName;
    private String startTime;
    private String endTime;
    private int wpm;
    private double accuracy;

    public AdminPracticeLogDTO() {}

    public AdminPracticeLogDTO(String username, String email, String levelName,
                               String startTime, String endTime, int wpm, double accuracy) {
        this.username = username;
        this.email = email;
        this.levelName = levelName;
        this.startTime = startTime;
        this.endTime = endTime;
        this.wpm = wpm;
        this.accuracy = accuracy;
    }

    // Getters and setters
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getLevelName() { return levelName; }
    public String getStartTime() { return startTime; }
    public String getEndTime() { return endTime; }
    public int getWpm() { return wpm; }
    public double getAccuracy() { return accuracy; }

    public void setUsername(String username) { this.username = username; }
    public void setEmail(String email) { this.email = email; }
    public void setLevelName(String levelName) { this.levelName = levelName; }
    public void setStartTime(String startTime) { this.startTime = startTime; }
    public void setEndTime(String endTime) { this.endTime = endTime; }
    public void setWpm(int wpm) { this.wpm = wpm; }
    public void setAccuracy(double accuracy) { this.accuracy = accuracy; }
}
