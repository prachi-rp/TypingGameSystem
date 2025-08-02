package client.beans;

import backend.dto.LeaderboardEntryDTO;
import backend.dto.LevelDTO;
import client.services.AdminService;
import client.services.GameService;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named("leaderboardBean")
@SessionScoped
public class LeaderboardBean implements Serializable {

    private List<LeaderboardEntryDTO> topPlayers;
    private int selectedLevelId;
    private List<LevelDTO> levels;

    private final GameService service = new GameService(); // for leaderboard API
    private final AdminService aservice = new AdminService(); // for fetching levels

    @Inject
    private LoginBean loginBean;

    @PostConstruct
    public void init() {
        // ✅ Don't change this - fetch levels
        levels = aservice.fetchLevels(loginBean.getToken());

        if (!levels.isEmpty()) {
            selectedLevelId = levels.get(0).getLevelId();
            loadLeaderboard(); // load leaderboard for first level
        }
    }

    public void loadLeaderboard() {
        service.setToken(loginBean.getToken()); // ✅ set JWT
        topPlayers = service.fetchTopPlayersByLevel(selectedLevelId);
    }

    // Getters & Setters (unchanged for dropdown)
    public List<LeaderboardEntryDTO> getTopPlayers() {
        return topPlayers;
    }

    public List<LevelDTO> getLevels() {
        return levels;
    }

    public int getSelectedLevelId() {
        return selectedLevelId;
    }

    public void setSelectedLevelId(int selectedLevelId) {
        this.selectedLevelId = selectedLevelId;
        loadLeaderboard(); // refresh leaderboard when level changes
    }
}
