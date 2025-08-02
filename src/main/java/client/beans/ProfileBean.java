package client.beans;

import client.services.AdminService;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;

import java.io.Serializable;

@Named("profileBean")
@SessionScoped
public class ProfileBean implements Serializable {

    private String username;
    private String email;
    private String password;

    @Inject
    private LoginBean loginBean;

    private final AdminService service = new AdminService();

    public void preloadData() {
        this.username = loginBean.getUsername();
    }

public String updateProfile() {
    int userId = loginBean.getGameBean().getUserId();
    String token = loginBean.getToken();

    boolean success = service.updateUserProfile(userId, username, password, token);

    if (success) {
        FacesContext.getCurrentInstance().addMessage(null,
            new FacesMessage("✅ Profile updated successfully!"));
        loginBean.setUsername(username); // update the name shown in header
    } else {
        FacesContext.getCurrentInstance().addMessage(null,
            new FacesMessage(FacesMessage.SEVERITY_ERROR, "Failed to update profile!", null));
    }

    return null;
}



    // Getters and Setters
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getEmail() { return loginBean.getEmail(); } // always synced

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
