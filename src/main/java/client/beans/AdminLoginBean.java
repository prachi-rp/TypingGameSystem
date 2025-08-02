package client.beans;

import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.context.FacesContext;
import jakarta.faces.application.FacesMessage;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import shared.Users;

import java.io.Serializable;

@Named("adminLoginBean")
@SessionScoped
public class AdminLoginBean implements Serializable {

    private String email;
    private String password;
    private Users loggedAdmin;

    @PersistenceContext(unitName = "TypingGamePU")
    private EntityManager em;

    public String login() {
        try {
            Users user = em.createQuery("SELECT u FROM Users u WHERE u.email = :email AND u.password = :password", Users.class)
                           .setParameter("email", email)
                           .setParameter("password", password)
                           .getSingleResult();

            if (!"admin".equalsIgnoreCase(user.getRole())) {
                FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("Access denied. Not an admin."));
                return null;
            }

            loggedAdmin = user;
            return "/admin/dashboard.xhtml?faces-redirect=true";

        } catch (Exception e) {
            FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage("Invalid login credentials."));
            return null;
        }
    }

    public String logout() {
        FacesContext.getCurrentInstance().getExternalContext().invalidateSession();
        return "/admin/login.xhtml?faces-redirect=true";
    }

    public boolean isLoggedIn() {
        return loggedAdmin != null;
    }

    public Users getLoggedAdmin() {
        return loggedAdmin;
    }

    // Getters & Setters
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
