package backend;

import backend.dto.LevelDTO;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import shared.Levels;
import java.util.List;
import java.util.stream.Collectors;
import shared.Levelcontent;
import shared.Practicelogs;
import shared.Userprogress;

@Path("/admin/levels")
@Stateless
public class AdminLevelResource {

    @PersistenceContext(unitName = "TypingGamePU")
    private EntityManager em;

@GET
@Produces(MediaType.APPLICATION_JSON)
public List<LevelDTO> getAllLevels() {
    return em.createQuery(
        "SELECT new backend.dto.LevelDTO(" +
        "l.levelId, l.levelName, c.content, l.difficulty, l.targetWPM, l.description) " +
        "FROM Levelcontent c JOIN c.levelId l", LevelDTO.class)
        .getResultList();
}




@POST
@Consumes(MediaType.APPLICATION_JSON)
public void addLevel(LevelDTO dto) {
    // 1. Create and save the Levels entity
    Levels level = new Levels();
    level.setLevelName(dto.getLevelName());
    level.setDifficulty(dto.getDifficulty());
    level.setTargetWPM(dto.getTargetWpm());
    level.setDescription(dto.getDescription());

    em.persist(level);
    em.flush(); // 🔑 Ensures levelId is generated

    // 2. Create and save the Levelcontent entity
    Levelcontent content = new Levelcontent();
    content.setLevelId(level); // associate with the persisted level
    content.setContent(dto.getContent());

    em.persist(content);
}


@PUT
@Path("/{id}")
@Consumes(MediaType.APPLICATION_JSON)
public void updateLevel(@PathParam("id") int id, LevelDTO dto) {
    Levels level = em.find(Levels.class, id);
    if (level != null) {
        level.setLevelName(dto.getLevelName());
        level.setDifficulty(dto.getDifficulty());
        level.setTargetWPM(dto.getTargetWpm());
        level.setDescription(dto.getDescription());
        em.merge(level);

        Levelcontent lc = em.createQuery("SELECT c FROM Levelcontent c WHERE c.levelId.levelId = :id", Levelcontent.class)
                            .setParameter("id", id)
                            .setMaxResults(1)
                            .getSingleResult();
        lc.setContent(dto.getContent());
        em.merge(lc);
    }
}


@DELETE
@Path("/{id}")
public Response deleteLevel(@PathParam("id") int id) {
    try {

      // 1. Delete practice logs for this level
    em.createQuery("DELETE FROM Practicelogs p WHERE p.levelId.levelId = :id", Practicelogs.class)
      .setParameter("id", id)
      .executeUpdate();

    // 2. Delete user progress for this level
    em.createQuery("DELETE FROM Userprogress u WHERE u.levelId.levelId = :id", Userprogress.class)
      .setParameter("id", id)
      .executeUpdate();

    // 3. Delete level content
    List<Levelcontent> contents = em.createQuery(
        "SELECT c FROM Levelcontent c WHERE c.levelId.levelId = :id", Levelcontent.class)
        .setParameter("id", id)
        .getResultList();
    for (Levelcontent c : contents) em.remove(c);

    // 4. Finally delete level
    Levels level = em.find(Levels.class, id);
    if (level != null) em.remove(level);

        return Response.ok().build();
    } catch (Exception e) {
        e.printStackTrace();
        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                       .entity("Error deleting level: " + e.getMessage())
                       .build();
    }
}


}
