/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package client.beans;

import backend.dto.AdminPracticeLogDTO;
import client.dto.PracticeLogDTO;
import client.services.AdminService;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author prach
 */
@Named("adminLogBean")
@SessionScoped
public class AdminLogBean implements Serializable {

    private List<AdminPracticeLogDTO> logs = new ArrayList<>();

    @Inject
    private LoginBean loginBean;

    private final AdminService service = new AdminService();

    @PostConstruct
    public void init() {
        logs = service.fetchPracticeLogs(loginBean.getToken());
    }

    public List<AdminPracticeLogDTO> getLogs() {
        return logs;
    }
}

