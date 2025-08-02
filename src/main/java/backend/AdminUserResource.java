package backend;

import backend.dto.UserDTO;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import shared.Users;
import java.util.List;
import java.util.stream.Collectors;

@Path("/admin/users")
@Stateless
public class AdminUserResource {

    @PersistenceContext(unitName = "TypingGamePU")
    private EntityManager em;

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<UserDTO> getAllUsers() {
        return em.createQuery("SELECT u FROM Users u", Users.class)
                 .getResultList()
                 .stream()
                 .map(u -> new UserDTO(
    u.getUserId(),
    u.getUsername(),
    u.getEmail(),
    u.getPassword(),
    u.getRole(),
    u.getDateCreated()
))

.collect(Collectors.toList());
    }
    
    
@DELETE
@Path("/{id}")
public Response deleteUser(@PathParam("id") int id) {
    Users user = em.find(Users.class, id);
    if (user != null) {
        em.remove(user);
        return Response.ok().build();
    }
    return Response.status(Response.Status.NOT_FOUND).build();
}



}
