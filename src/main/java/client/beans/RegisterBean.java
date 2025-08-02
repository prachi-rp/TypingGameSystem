package client.beans;

import client.services.AdminService;
import jakarta.inject.Named;
import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import java.io.Serializable;

@Named("registerBean")
@RequestScoped
public class RegisterBean implements Serializable {

    private String email;
    private String username;
    private String password;

    private final AdminService adminService = new AdminService();

    public String register() {
        boolean success = adminService.registerUser(email, username, password);
        if (success) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage("Registered successfully!"));
            return "/pages/login.xhtml?faces-redirect=true";
        } else {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Registration failed!", null));
            return null;
        }
    }

    // Getters and setters
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
