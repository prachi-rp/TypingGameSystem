package backend;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import java.security.Key;

import client.dto.UserLoginDTO;
import shared.Users;

@Path("/auth")
@Stateless
public class AuthResource {

    @PersistenceContext(unitName = "TypingGamePU")
    private EntityManager em;

    // ✅ MUST BE AT LEAST 256 bits (32+ characters)
    private static final String SECRET_KEY = "MyTypingGameJWTKeySuperSecure_2025_123456";

    private static final Key SIGNING_KEY = Keys.hmacShaKeyFor(SECRET_KEY.getBytes(StandardCharsets.UTF_8));

    @POST
    @Path("/login")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response login(UserLoginDTO loginData) {
        try {
            System.out.println("Login attempt: " + loginData.email + " / " + loginData.password);

            Users user = em.createQuery(
                    "SELECT u FROM Users u WHERE u.email = :email AND u.password = :password",
                    Users.class)
                .setParameter("email", loginData.email)
                .setParameter("password", loginData.password)
                .getSingleResult();

            System.out.println("User found: " + user.getUsername());

            String token = Jwts.builder()
                    .setSubject(user.getUsername())
                    .claim("role", user.getRole())
                    .claim("userId", user.getUserId())
                    .setIssuedAt(new Date())
                    .setExpiration(new Date(System.currentTimeMillis() + 86400000)) // 1 day validity
                    .signWith(SIGNING_KEY, SignatureAlgorithm.HS256)
                    .compact();




            String responseJson = "{\"token\":\"" + token + "\"}";
            return Response.ok(responseJson, MediaType.APPLICATION_JSON).build();

        } catch (NoResultException e) {
            System.out.println("No user found with given credentials.");
            return Response.status(Response.Status.UNAUTHORIZED)
                    .entity("{\"error\":\"Invalid credentials\"}").build();

        } catch (Exception e) {
            e.printStackTrace();
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("{\"error\":\"Something went wrong on the server.\"}").build();
        }
    }
}
