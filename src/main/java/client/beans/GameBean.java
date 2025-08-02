package client.beans;

import backend.dto.LevelDTO;
import client.dto.PracticeLogDTO;
import client.dto.UserProgressDTO;
import client.services.GameService;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

import java.io.IOException;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

@Named("gameBean")
@SessionScoped
public class GameBean implements Serializable {

    private String currentLevelText = "";
    private String userInput = "";
    private int levelId = 1;
    private String typedChar;

    private String levelName;
    private String difficulty = "beginner";
    private int wpm;
    private double accuracy;
    private int progress;
    private boolean typingStarted = false;

    private long startTimestamp;
    private long endTimestamp;
    private int starsEarned;
    private String practiceTime;
    private int highScore;

    private String jwtToken;
    private int userId;

    private final GameService service = new GameService();

    // Word-by-word logic
    private List<String> wordList = new ArrayList<>();
    private int currentWordIndex = 0;
    private boolean showWordByWord = false;
    private boolean isExtremeTimerRunning = false;
    private boolean extremeTimerStarted = false;
    private long extremeStartTime;

    private String displayText = "";   // shown to user (with substitutions if needed)
    private String originalText = "";  // actual content user must type
    private Timer revealTimer;

    @PostConstruct
    public void init() {
        loadLevel();
    }

    public void loadLevel() {
        service.setToken(jwtToken);
        LevelDTO levelDTO = service.fetchLevelById(levelId);

        this.levelName = levelDTO.getLevelName();
        this.difficulty = levelDTO.getDifficulty().toLowerCase();
        this.userInput = "";
        this.typingStarted = false;
        this.wpm = 0;
        this.accuracy = 0;
        this.progress = 0;
        this.currentWordIndex = 0;
        this.isExtremeTimerRunning = false;
        this.extremeTimerStarted = false;
        this.currentLevelText = "";
        this.displayText = "";
        this.originalText = levelDTO.getContent();

        switch (difficulty) {
            case "easy":
                displayText = applyCharacterSubstitution(originalText);
                currentLevelText = displayText;
                break;

            case "medium":
                wordList = List.of(originalText.split("\\s+"));
                showWordByWord = true;
                currentLevelText = "";
                displayWordsGradually();
                break;

            case "high":
                wordList = List.of(originalText.split("\\s+"));
                wordList = wordList.stream()
                                      .map(this::applyCharacterSubstitution)
                                       .collect(Collectors.toList());
                showWordByWord = true;
                currentLevelText = "";
                displayWordsGradually();
                break;


            case "extreme":
                wordList = List.of(originalText.split("\\s+"));
                wordList = wordList.stream()
                                   .map(this::applyCharacterSubstitution)
                                   .collect(Collectors.toList());
                showWordByWord = true;
                currentLevelText = "";
                displayWordsGradually();

                if (!extremeTimerStarted) {
                extremeTimerStarted = true;
                startExtremeTimer(); // timer should trigger time-over logic
                }
                break;


            default: // beginner
                currentLevelText = originalText;
        }
    }

    private void displayWordsGradually() {
        revealTimer = new Timer();
        List<String> revealed = new ArrayList<>();

        revealTimer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                if (currentWordIndex < wordList.size()) {
                    revealed.add(wordList.get(currentWordIndex));
                    currentLevelText = String.join(" ", revealed);
                    currentWordIndex++;
                } else {
                    revealTimer.cancel();
                }
            }
        }, 0, 1500);
    }

    private String applyCharacterSubstitution(String text) {
        return text.replace('a', '@')
                .replace('h', '#')
                .replace('s', '$')
                .replace('i', '!')
                .replace('o', '0')
                .replace('e', '3');
    }

    private void startExtremeTimer() {
        this.extremeStartTime = System.currentTimeMillis();
        this.isExtremeTimerRunning = true;

        new Thread(() -> {
            try {
                Thread.sleep(20000); // 20 seconds 
                if (isExtremeTimerRunning) {
                    endTimestamp = System.currentTimeMillis();
                    this.isExtremeTimerRunning = false;
                    submit();
                    FacesContext.getCurrentInstance().getExternalContext()
                            .redirect("result.xhtml?timesUp=true");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();
    }

    public void processKey() {
        if (typedChar != null && typedChar.length() == 1) {
            if (!typingStarted) {
                typingStarted = true;
                startTimestamp = System.currentTimeMillis();
            }

            userInput += typedChar;
            typedChar = "";

            updateStats();

            if (userInput.length() >= originalText.length()) {
                endTimestamp = System.currentTimeMillis();
                isExtremeTimerRunning = false;

                submit();
                try {
                    FacesContext.getCurrentInstance().getExternalContext()
                            .redirect("result.xhtml");
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void updateStats() {
        wpm = calculateWPM();
        accuracy = calculateAccuracy();
        progress = calculateProgress();
    }

    public int calculateWPM() {
        long duration = System.currentTimeMillis() - startTimestamp;
        double minutes = duration / 60000.0;
        int wordCount = userInput.trim().split("\\s+").length;
        return minutes > 0 ? (int) (wordCount / minutes) : 0;
    }

    public double calculateAccuracy() {
        int correct = 0;
        for (int i = 0; i < Math.min(userInput.length(), originalText.length()); i++) {
            if (userInput.charAt(i) == originalText.charAt(i)) correct++;
        }
        return userInput.length() > 0
                ? Math.round((correct * 100.0) / userInput.length() * 10.0) / 10.0
                : 0;
    }

    public int calculateProgress() {
        return Math.min((userInput.length() * 100) / originalText.length(), 100);
    }

    public String getCharCssClass(int index) {
        if (index < userInput.length()) {
            return userInput.charAt(index) == originalText.charAt(index) ? "correct" : "incorrect";
        } else if (index == userInput.length()) {
            return "current";
        }
        return "upcoming";
    }

    public List<Character> getCharacterList() {
        List<Character> chars = new ArrayList<>();
        for (char c : currentLevelText.toCharArray()) chars.add(c);
        return chars;
    }

    public String submit() {
        updateStats();
        service.setToken(jwtToken);

        String startTime = new SimpleDateFormat("HH:mm:ss").format(new Date(startTimestamp));
        String endTime = new SimpleDateFormat("HH:mm:ss").format(new Date(endTimestamp));

        PracticeLogDTO log = new PracticeLogDTO(userId, levelId, startTime, endTime, wpm, accuracy);
        service.submitResult(log);

        int targetWPM = service.getTargetWPM(levelId);
        double percent = (wpm * 100.0) / targetWPM;

        if (percent >= 100) starsEarned = 3;
        else if (percent >= 60) starsEarned = 2;
        else if (percent >= 30) starsEarned = 1;
        else starsEarned = 0;

        highScore = (int) ((wpm * 1.5) + (accuracy * 1.2) + (starsEarned * 10));

        UserProgressDTO dto = new UserProgressDTO();
        dto.setUserId(userId);
        dto.setLevelId(levelId);
        dto.setWpm(wpm);
        dto.setStarsEarned(starsEarned);
        dto.setPracticeTime(getPracticeTime());
        dto.setHighScore(highScore);

        service.saveProgress(dto);
        return "result.xhtml?faces-redirect=true";
    }

    public String resetGame() {
        loadLevel();
        return "play.xhtml?faces-redirect=true";
    }

    public String nextLevel() {
        if (starsEarned == 0) return "result.xhtml?faces-redirect=true";

        List<Integer> allLevelIds = service.getAllLevelIds();
        int currentIndex = allLevelIds.indexOf(levelId);

        if (currentIndex != -1 && currentIndex + 1 < allLevelIds.size()) {
            levelId = allLevelIds.get(currentIndex + 1);
            loadLevel();
            return "play.xhtml?faces-redirect=true";
        }
        return "home.xhtml?faces-redirect=true";
    }

    // Getters & Setters
    public String getTypedChar() { return typedChar; }
    public void setTypedChar(String typedChar) { this.typedChar = typedChar; }
    public String getCurrentLevelText() { return currentLevelText; }
    public String getUserInput() { return userInput; }
    public int getLevelId() { return levelId; }
    public void setLevelId(int levelId) { this.levelId = levelId; }
    public String getLevelName() { return levelName; }
    public void setLevelName(String levelName) { this.levelName = levelName; }
    public int getWpm() { return wpm; }
    public double getAccuracy() { return accuracy; }
    public int getProgress() { return progress; }
    public int getStarsEarned() { return starsEarned; }
    public String getPracticeTime() {
        long millis = endTimestamp - startTimestamp;
        long seconds = millis / 1000;
        long minutes = seconds / 60;
        return String.format("%02dm %02ds", minutes, seconds % 60);
    }
    public int getHighScore() {
        return (int)((wpm * 1.5) + (accuracy * 1.2) + (starsEarned * 10));
    }
    public String getJwtToken() { return jwtToken; }
    public void setJwtToken(String jwtToken) { this.jwtToken = jwtToken; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }
}
