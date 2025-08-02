/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package backend;

import jakarta.ejb.Stateless;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.text.SimpleDateFormat;
import java.util.Date;
import shared.Users;

/**
 *
 * @author prach
 */
@Stateless
@Path("/users")
public class UserResource {

    @PersistenceContext(unitName = "TypingGamePU")
    private EntityManager em;

@POST
@Consumes(MediaType.APPLICATION_JSON)
public Response createUser(Users user) {
    if (user.getEmail() == null || user.getUsername() == null || user.getPassword() == null) {
        return Response.status(Response.Status.BAD_REQUEST).entity("Missing fields").build();
    }

    user.setRole("user"); // default role

    // Set current timestamp
    String now = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    user.setDateCreated(now);

    em.persist(user);
    return Response.ok().build();
}



    @GET
    @Path("/{id}")
    public Users getUser(@PathParam("id") int id) {
        return em.find(Users.class, id);
    }
    
    
    
@PUT
@Path("/update/{id}")
@Consumes(MediaType.APPLICATION_JSON)
public Response updateUser(@PathParam("id") int id, Users updatedUser) {
    Users user = em.find(Users.class, id);
    if (user != null) {
        user.setUsername(updatedUser.getUsername());

        if (updatedUser.getPassword() != null && !updatedUser.getPassword().isEmpty()) {
            user.setPassword(updatedUser.getPassword());
        }

        em.merge(user); // ✅ This line is essential to persist changes
        return Response.ok().build();
    }
    return Response.status(Response.Status.NOT_FOUND).build();
}


}

