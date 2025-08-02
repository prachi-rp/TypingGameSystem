package backend;

import backend.dto.LevelDTO;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.ArrayList;
import java.util.List;
import shared.Levelcontent;
import shared.Levels;

@Path("/levels")
@Stateless
public class LevelResource {

    @PersistenceContext(unitName = "TypingGamePU")
    private EntityManager em;

@GET
@Path("/raw") // returns raw Levels (not recommended unless needed)
@Produces(MediaType.APPLICATION_JSON)
public List<Levels> getAllLevels() {
    return em.createQuery("SELECT l FROM Levels l", Levels.class).getResultList();
}

@GET
@Produces(MediaType.APPLICATION_JSON) // this will be default `/api/levels`
public List<LevelDTO> getAllLevelDTOs() {
    List<Levels> levels = em.createQuery("SELECT l FROM Levels l", Levels.class).getResultList();
    List<LevelDTO> dtos = new ArrayList<>();

    for (Levels level : levels) {
        Levelcontent content = em.createQuery(
            "SELECT c FROM Levelcontent c WHERE c.levelId = :levelId", Levelcontent.class)
            .setParameter("levelId", level)
            .setMaxResults(1)
            .getResultStream()
            .findFirst()
            .orElse(null);

        dtos.add(new LevelDTO(
            level.getLevelId(),
            level.getLevelName(),
            content != null ? content.getContent() : "",
            level.getDifficulty(),
            level.getTargetWPM(),
            level.getDescription()
        ));
    }

    return dtos;
}



    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public LevelDTO getLevelContent(@PathParam("id") int levelId) {
        try {
            Levels level = em.find(Levels.class, levelId);
            Levelcontent content = em.createQuery(
                "SELECT l FROM Levelcontent l WHERE l.levelId = :levelId", Levelcontent.class)
                .setParameter("levelId", level)
                .setMaxResults(1)
                .getSingleResult();

            return new LevelDTO(
                level.getLevelId(),
                level.getLevelName(),
                content.getContent(),
                level.getDifficulty(),
                level.getTargetWPM(),
                level.getDescription()
            );
        } catch (NoResultException e) {
            throw new NotFoundException("Level content not found for levelId: " + levelId);
        }
    }
}
