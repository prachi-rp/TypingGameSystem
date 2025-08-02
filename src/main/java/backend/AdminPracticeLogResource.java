package backend;

import backend.dto.AdminPracticeLogDTO;
import client.dto.PracticeLogDTO;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import java.util.stream.Collectors;
import shared.Practicelogs;

@Path("/admin/practicelogs")
@Stateless
public class AdminPracticeLogResource {

    @PersistenceContext(unitName = "TypingGamePU")
    private EntityManager em;

// backend/AdminPracticeLogResource.java
@GET
@Produces(MediaType.APPLICATION_JSON)
public List<AdminPracticeLogDTO> getAllPracticeLogs() {
    return em.createQuery("SELECT p FROM Practicelogs p", Practicelogs.class)
             .getResultList()
             .stream()
             .map(p -> new AdminPracticeLogDTO(
                 p.getUserId().getUsername(),
                 p.getUserId().getEmail(),
                 p.getLevelId().getLevelName(),
                 p.getStartTime(),
                 p.getEndTime(),
                 p.getWpm(),
                 p.getAccuracy()
             )).collect(Collectors.toList());
}




}
