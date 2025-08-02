package client.beans;

import client.services.AdminService;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;

@Named("adminDashboardBean")
@RequestScoped
public class AdminDashboardBean {

    private int totalUsers;
    private int totalLevels;
    private int totalLogs;

    private final AdminService service = new AdminService();

    @Inject
    private LoginBean loginBean;

    @PostConstruct
    public void init() {
        String token = loginBean.getToken();
        totalUsers = service.fetchUsers(token).size();
        totalLevels = service.fetchLevels(token).size();
        totalLogs = service.fetchPracticeLogs(token).size(); // Add this in service if needed
    }

    public int getTotalUsers() {
        return totalUsers;
    }

    public int getTotalLevels() {
        return totalLevels;
    }

    public int getTotalLogs() {
        return totalLogs;
    }
}
