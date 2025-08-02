package backend;

import backend.dto.UnlockedLevelDTO;
import client.dto.UserProgressDTO;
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
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import shared.Levels;
import shared.Users;
import shared.Userprogress;

@Path("/progress")
@Stateless
public class ProgressResource {

    @PersistenceContext(unitName = "TypingGamePU")
    private EntityManager em;

    @POST
@Consumes(MediaType.APPLICATION_JSON)
@Transactional
public Response saveProgress(UserProgressDTO dto, @Context HttpHeaders headers) {
    try {
        System.out.println("🛬 Incoming progress DTO: " + dto.getUserId() + ", " + dto.getLevelId() + ", " + dto.getWpm());

        // 1. Validate user & level
        Users user = em.find(Users.class, dto.getUserId());
        Levels level = em.find(Levels.class, dto.getLevelId());

        if (user == null || level == null) {
            System.err.println("❌ User or level not found!");
            return Response.status(Response.Status.BAD_REQUEST).entity("Invalid user or level").build();
        }

        // 2. Check if record already exists
        Userprogress existing = em.createQuery(
            "SELECT p FROM Userprogress p WHERE p.userId.userId = :uid AND p.levelId.levelId = :lid", Userprogress.class)
            .setParameter("uid", user.getUserId())
            .setParameter("lid", level.getLevelId())
            .getResultStream()
            .findFirst()
            .orElse(null);

        if (existing != null) {
            System.out.println("🔁 Updating existing UserProgress entry");
            existing.setWpm(dto.getWpm());
            existing.setStarsEarned(dto.getStarsEarned());
            existing.setPracticeTime(dto.getPracticeTime());
            existing.setHighScore(dto.getHighScore());
            em.merge(existing);
        } else {
            System.out.println("✅ Creating new UserProgress entry");
            Userprogress progress = new Userprogress();
            progress.setUserId(user);
            progress.setLevelId(level);
            progress.setWpm(dto.getWpm());
            progress.setStarsEarned(dto.getStarsEarned());
            progress.setPracticeTime(dto.getPracticeTime());
            progress.setHighScore(dto.getHighScore());
            em.persist(progress);
        }

        return Response.ok().build();
    } catch (Exception e) {
        e.printStackTrace();
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR).entity("Error saving progress").build();
    }
}

@GET
@Path("/unlocked-levels/{userId}")
@Produces(MediaType.APPLICATION_JSON)
public Response getUnlockedLevels(@PathParam("userId") int userId) {
    List<Levels> allLevels = em.createQuery("SELECT l FROM Levels l ORDER BY l.levelId", Levels.class).getResultList();

    Map<Integer, Integer> starsByLevel = new HashMap<>();
    List<Userprogress> progressList = em.createQuery(
        "SELECT p FROM Userprogress p WHERE p.userId.userId = :uid", Userprogress.class)
        .setParameter("uid", userId)
        .getResultList();

    for (Userprogress progress : progressList) {
        starsByLevel.put(progress.getLevelId().getLevelId(), progress.getStarsEarned());
    }

    List<UnlockedLevelDTO> result = new ArrayList<>();
    boolean unlockNext = true;

    for (Levels level : allLevels) {
        int stars = starsByLevel.getOrDefault(level.getLevelId(), 0);
        boolean unlocked = stars > 0 || unlockNext;

        result.add(new UnlockedLevelDTO(
            level.getLevelId(),
            level.getLevelName(),
            stars,
            unlocked
        ));

        unlockNext = stars > 0; // next level unlocked only if this level is cleared
    }

    return Response.ok(result).build();
}

@GET
@Path("/user/{id}")
@Produces(MediaType.APPLICATION_JSON)
public Response getUserProgress(@PathParam("id") int userId) {
    try {
        List<Userprogress> progressList = em.createQuery("SELECT p FROM Userprogress p WHERE p.userId.userId = :userId", Userprogress.class)
            .setParameter("userId", userId)
            .getResultList();

        List<UserProgressDTO> dtoList = new ArrayList<>();
        for (Userprogress progress : progressList) {
            UserProgressDTO dto = new UserProgressDTO();
            dto.setLevelId(progress.getLevelId().getLevelId());
            dto.setStarsEarned(progress.getStarsEarned());
            dtoList.add(dto);
        }

        return Response.ok(dtoList).build(); // ✅ Always return 200 with empty list if needed
    } catch (Exception e) {
        e.printStackTrace();
        return Response.serverError().build(); // Optional: log only if real failure
    }
}




}
