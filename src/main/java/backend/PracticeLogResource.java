package backend;

import backend.dto.LeaderboardEntryDTO;
import client.dto.PracticeLogDTO;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import shared.Levels;
import shared.Practicelogs;
import shared.Users;

@Path("/logs")
@Stateless
public class PracticeLogResource {

    @PersistenceContext(unitName = "TypingGamePU")
    private EntityManager em;

@GET
@Path("/top/{levelId}")
@Produces(MediaType.APPLICATION_JSON)
public List<LeaderboardEntryDTO> getTopPlayers(@PathParam("levelId") int levelId) {
    return em.createQuery(
        "SELECT NEW backend.dto.LeaderboardEntryDTO(u.username, p.levelId.levelId, p.wpm, " +
        "(SELECT MAX(l.accuracy) FROM Practicelogs l WHERE l.userId.userId = u.userId AND l.levelId.levelId = :levelId), " +
        "p.starsEarned, p.highScore) " +
        "FROM Userprogress p JOIN Users u ON p.userId.userId = u.userId " +
        "WHERE p.levelId.levelId = :levelId " +
        "ORDER BY p.highScore DESC", LeaderboardEntryDTO.class)
        .setParameter("levelId", levelId)
        .setMaxResults(5)
        .getResultList();
}


@POST
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@Transactional
public Response savePracticeLog(PracticeLogDTO dto) {
    try {
        Practicelogs log = new Practicelogs();

        // Find referenced entities
        Users user = em.find(Users.class, dto.userId);
        Levels level = em.find(Levels.class, dto.levelId);

        if (user == null || level == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Invalid user or level ID").build();
        }

        log.setUserId(user);
        log.setLevelId(level);
        log.setStartTime(dto.startTime);
        log.setEndTime(dto.endTime);
        log.setWpm(dto.wpm);
        log.setAccuracy((float) dto.accuracy);

        em.persist(log);

        return Response.ok("{\"status\":\"saved\"}").build();
    } catch (Exception e) {
        e.printStackTrace();
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("{\"error\":\"Failed to save practice log.\"}").build();
    }
}


@GET
@Path("/leaderboard/{levelId}")
@Produces(MediaType.APPLICATION_JSON)
public List<LeaderboardEntryDTO> getTopPlayersByLevel(@PathParam("levelId") int levelId) {
    return em.createQuery(
        "SELECT NEW backend.dto.LeaderboardEntryDTO(u.username, p.wpm, p.accuracy, p.stars, p.highscore) " +
        "FROM Userprogress p JOIN Users u ON p.userId.userId = u.userId " +
        "WHERE p.levelId.levelId = :levelId ORDER BY p.highscore DESC", LeaderboardEntryDTO.class)
        .setParameter("levelId", levelId)
        .setMaxResults(5)
        .getResultList();
}

}
