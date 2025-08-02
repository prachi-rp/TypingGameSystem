package client.beans;

import backend.dto.UserDTO;
import client.services.AdminService;
import jakarta.annotation.PostConstruct;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;

import java.io.Serializable;
import java.util.List;

@Named("adminUserBean")
@SessionScoped
public class AdminUserBean implements Serializable {

    private List<UserDTO> users;

    private final AdminService service = new AdminService();

    @Inject
    private LoginBean loginBean; // ✅ to get token

//    @PostConstruct
//    public void init() {
//        users = service.fetchUsers(loginBean.getToken()); // ✅ pass token
//    }
    public void deleteUser(int userId) {
    service.deleteUser(userId, loginBean.getToken());
    users = service.fetchUsers(loginBean.getToken()); // Refresh
}


    public List<UserDTO> getUsers() {
        return service.fetchUsers(loginBean.getToken());
    }
private int selectedUserId;

public void setSelectedUserId(int id) {
    this.selectedUserId = id;
}

public int getSelectedUserId() {
    return selectedUserId;
}




}
