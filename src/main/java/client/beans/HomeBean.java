package client.beans;

import backend.dto.LevelDTO;
import client.dto.UserProgressDTO;
import client.services.AdminService;
import client.services.GameService;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.*;

@Named("homeBean")
@SessionScoped
public class HomeBean implements Serializable {

    private List<LevelDTO> levels = new ArrayList<>();
    private List<UserProgressDTO> progressList = new ArrayList<>();

    @Inject
    private LoginBean loginBean;

    @Inject
    private GameBean gameBean;

    private final GameService gameService = new GameService();
    private final AdminService adminService = new AdminService();

    public List<LevelDTO> getLevels() {
        refreshData(); // Refresh levels + progress each time it's accessed
        return levels;
    }

    private void refreshData() {
        gameService.setToken(loginBean.getToken());

        levels = adminService.fetchLevels(loginBean.getToken());
        progressList = gameService.getUserProgress(loginBean.getGameBean().getUserId());

        for (LevelDTO level : levels) {
            for (UserProgressDTO progress : progressList) {
                if (progress.getLevelId() == level.getLevelId()) {
                    level.setStarsEarned(progress.getStarsEarned());
                }
            }
        }
    }

    public boolean isUnlocked(LevelDTO level) {
    if (levels == null || levels.isEmpty()) return false;

    levels.sort(Comparator.comparing(LevelDTO::getLevelId)); // Sort by ID

    // Always unlock first level
    if (levels.get(0).getLevelId() == level.getLevelId()) {
        return true;
    }

    // Find index of this level
    for (int i = 1; i < levels.size(); i++) {
        if (levels.get(i).getLevelId() == level.getLevelId()) {
            LevelDTO prev = levels.get(i - 1); // immediate previous level

            // Check if user earned at least 1 star in previous level
            for (UserProgressDTO progress : progressList) {
                if (progress.getLevelId() == prev.getLevelId() && progress.getStarsEarned() > 0) {
                    return true;
                }
            }
        }
    }

    return false;
}

    public String startLevel(LevelDTO level) {
        if (!isUnlocked(level)) return null;

        gameBean.setLevelId(level.getLevelId());
        gameBean.setLevelName(level.getLevelName());
        gameBean.loadLevel();
        return "/pages/play.xhtml?faces-redirect=true";
    }
}
