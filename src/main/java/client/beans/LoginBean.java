package client.beans;

import client.services.AdminService;
import client.services.GameService;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import java.io.Serializable;

@Named("loginBean")
@SessionScoped
public class LoginBean implements Serializable {
    private String email;
    private String password;
    private String token;
    private String username;
    @Inject
    private GameBean gameBean;

    private final GameService service = new GameService();
    private final AdminService Aservice = new AdminService();

public String login() {
    token = service.authenticate(email, password);
    if (token != null) {
        int userId = Aservice.extractUserId(token);
        String extractedUsername = Aservice.extractUsername(token); // 👈 Get username

        gameBean.setJwtToken(token);
        gameBean.setUserId(userId);
        service.setToken(token); // So GameService uses it too
        this.username = extractedUsername; // 👈 Save it in LoginBean

        return "/pages/home.xhtml?faces-redirect=true";
    } else {
        FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Login failed!"));
        return null;
    }
}



    public String logout() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "/pages/login.xhtml?faces-redirect=true";
    }

    public boolean isLoggedIn() {
        return token != null;
    }

    // ✅ Missing token getter
    public String getToken() {
        return token;
    }
    
    public String getUsername() { return username; }

    // Getters & Setters
    public void setUsername(String username) {
        this.username = username;
    }

    public GameBean getGameBean() {
        return gameBean;
    }

    public void setGameBean(GameBean gameBean) {
        this.gameBean = gameBean;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
