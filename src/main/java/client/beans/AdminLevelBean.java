package client.beans;

import backend.dto.LevelDTO;
import client.services.AdminService;
import jakarta.annotation.PostConstruct;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;

import java.io.Serializable;
import java.util.List;

@Named("adminLevelBean")
@SessionScoped
public class AdminLevelBean implements Serializable {

    private List<LevelDTO> levels;
    private LevelDTO newLevel = new LevelDTO();

    private final AdminService service = new AdminService();

    @Inject
    private LoginBean loginBean; // 🔐 For token access

    @PostConstruct
    public void init() {
        loadLevels(); // ✅ clean method
    }
    
    private LevelDTO selectedLevel = new LevelDTO();

public LevelDTO getSelectedLevel() {
    return selectedLevel;
}

public void setSelectedLevel(LevelDTO selectedLevel) {
    this.selectedLevel = selectedLevel;
}

public String updateSelectedLevel() {
    service.updateLevel(selectedLevel, loginBean.getToken());
    loadLevels();
    return null;
}

public String deleteSelectedLevel() {
    service.deleteLevel(selectedLevel.getLevelId(), loginBean.getToken());
    loadLevels();
    return null;
}


    public void loadLevels() {
        levels = service.fetchLevels(loginBean.getToken());
    }

    public List<LevelDTO> getLevels() {
        return levels;
    }

    public LevelDTO getNewLevel() {
        return newLevel;
    }

    public void setNewLevel(LevelDTO newLevel) {
        this.newLevel = newLevel;
    }

    public String addLevel() {
        service.addLevel(newLevel, loginBean.getToken());
        newLevel = new LevelDTO(); // clear form
        loadLevels(); // refresh
        return null;
    }

    public String updateLevel(LevelDTO level) {
        service.updateLevel(level, loginBean.getToken());
        loadLevels(); // refresh
        return null;
    }

    public String deleteLevel(LevelDTO level) {
        service.deleteLevel(level.getLevelId(), loginBean.getToken());
        loadLevels(); // refresh
        return null;
    }
}
