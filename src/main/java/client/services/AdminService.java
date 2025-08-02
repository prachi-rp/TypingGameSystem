package client.services;

import backend.dto.AdminPracticeLogDTO;
import backend.dto.LevelDTO;
import backend.dto.UserDTO;
import client.dto.PracticeLogDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class AdminService {
    private final ObjectMapper mapper = new ObjectMapper();

    private final String BASE_URL = "http://localhost:8080/TypingGameWeb/api";

    // ✅ MUST match backend's SECRET_KEY exactly (min 32 chars)
    private static final String SECRET_KEY = "MyTypingGameJWTKeySuperSecure_2025_123456";

    /**
     * Extract userId from JWT securely.
     */
    public int extractUserId(String jwtToken) {
        return Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY.getBytes(StandardCharsets.UTF_8))
                .build()
                .parseClaimsJws(jwtToken)
                .getBody()
                .get("userId", Integer.class);
    }

    /**
     * GET all levels with optional token (secured)
     */
    public List<LevelDTO> fetchLevels(String jwtToken) {
        try {
            URL url = new URL(BASE_URL + "/admin/levels");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Authorization", "Bearer " + jwtToken);

            Scanner sc = new Scanner(conn.getInputStream());
            String json = sc.useDelimiter("\\A").next();
            sc.close();

            LevelDTO[] arr = mapper.readValue(json, LevelDTO[].class);
            return Arrays.asList(arr);

        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }


    
    /**
     * POST with JWT Authorization
     */
    public void postJson(String path, Object data, String jwtToken) {
        try {
            URL url = new URL(BASE_URL + path);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setDoOutput(true);
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setRequestProperty("Authorization", "Bearer " + jwtToken);

            String json = mapper.writeValueAsString(data);
            try (OutputStream os = conn.getOutputStream()) {
                os.write(json.getBytes(StandardCharsets.UTF_8));
            }
            conn.getResponseCode();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * PUT with token
     */
    public void putJson(String path, Object data, String jwtToken) {
        try {
            URL url = new URL(BASE_URL + path);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("PUT");
            conn.setDoOutput(true);
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setRequestProperty("Authorization", "Bearer " + jwtToken);

            String json = mapper.writeValueAsString(data);
            try (OutputStream os = conn.getOutputStream()) {
                os.write(json.getBytes(StandardCharsets.UTF_8));
            }
            conn.getResponseCode();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * DELETE with token
     */
    public void delete(String path, String jwtToken) {
        try {
            URL url = new URL(BASE_URL + path);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("DELETE");
            conn.setRequestProperty("Authorization", "Bearer " + jwtToken);
            conn.getResponseCode();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Utility methods with default path + token forwarding
    public void addLevel(LevelDTO level, String jwtToken) {
        postJson("/admin/levels", level, jwtToken);
    }

    public void updateLevel(LevelDTO level, String jwtToken) {
        putJson("/admin/levels/" + level.getLevelId(), level, jwtToken);
    }

    public void deleteLevel(int id, String jwtToken) {
        delete("/admin/levels/" + id, jwtToken);
    }

    public List<UserDTO> fetchUsers(String jwtToken) {
        try {
            URL url = new URL(BASE_URL + "/admin/users"); // ✅ Correct
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Authorization", "Bearer " + jwtToken);

            Scanner sc = new Scanner(conn.getInputStream());
            String json = sc.useDelimiter("\\A").next();
            sc.close();

            UserDTO[] arr = mapper.readValue(json, UserDTO[].class);
            return Arrays.asList(arr);
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    

    public void deleteUser(int userId, String jwtToken) {
    delete("/admin/users/" + userId, jwtToken);
}



public String extractUsername(String token) {
    try {
        Claims claims = Jwts.parserBuilder()
                .setSigningKey(SECRET_KEY.getBytes(StandardCharsets.UTF_8))
                .build()
                .parseClaimsJws(token)
                .getBody();

        return claims.getSubject(); // 👈 should return username
    } catch (Exception e) {
        e.printStackTrace();
        return null;
    }
}


public boolean updateUserProfile(int userId, String newUsername, String newPassword, String jwtToken) {
    try {
        URL url = new URL(BASE_URL + "/users/update/" + userId);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("PUT");
        conn.setDoOutput(true);
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setRequestProperty("Authorization", "Bearer " + jwtToken); // ✅ ADD THIS

        String json = String.format("{\"username\":\"%s\",\"password\":\"%s\"}", newUsername, newPassword);
        try (OutputStream os = conn.getOutputStream()) {
            os.write(json.getBytes(StandardCharsets.UTF_8));
        }

        return conn.getResponseCode() == 200;
    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}


public boolean registerUser(String email, String username, String password) {
    try {
        URL url = new URL("http://localhost:8080/TypingGameWeb/api/users");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setDoOutput(true);
        conn.setRequestProperty("Content-Type", "application/json");

        String json = String.format("{\"email\":\"%s\",\"username\":\"%s\",\"password\":\"%s\"}", 
                                     email, username, password);

        try (OutputStream os = conn.getOutputStream()) {
            os.write(json.getBytes(StandardCharsets.UTF_8));
        }

        return conn.getResponseCode() == 200;
    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}


public List<AdminPracticeLogDTO> fetchPracticeLogs(String jwtToken) {
    try {
        URL url = new URL(BASE_URL + "/admin/practicelogs");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("Authorization", "Bearer " + jwtToken);

        Scanner sc = new Scanner(conn.getInputStream());
        String json = sc.useDelimiter("\\A").next();
        sc.close();

        AdminPracticeLogDTO[] logs = mapper.readValue(json, AdminPracticeLogDTO[].class);
        return Arrays.asList(logs);
    } catch (Exception e) {
        e.printStackTrace();
        return new ArrayList<>();
    }
}




}
