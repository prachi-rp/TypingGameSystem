package client.services;

import backend.dto.LeaderboardEntryDTO;
import backend.dto.LevelDTO;
import client.dto.PracticeLogDTO;
import client.dto.UserProgressDTO;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.HttpURLConnection;
import java.net.URL;
import java.io.OutputStream;
import java.util.Scanner;
import java.util.List;
import java.util.Arrays;
import java.util.ArrayList;

public class GameService {
    private final ObjectMapper mapper = new ObjectMapper();
private final String BASE_URL = "http://localhost:8080/TypingGameWeb/api";

    private String jwtToken; // store token in memory for use in headers

    public void setToken(String token) {
        this.jwtToken = token;
    }

public String fetchLevelContent(int levelId) {
    try {
        URL url = new URL(BASE_URL + "/levels/" + levelId);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("Authorization", "Bearer " + jwtToken);
        conn.setRequestProperty("Accept", "application/json");

        Scanner sc = new Scanner(conn.getInputStream());
        StringBuilder json = new StringBuilder();
        while (sc.hasNext()) json.append(sc.nextLine());

        LevelDTO dto = mapper.readValue(json.toString(), LevelDTO.class);
        return dto.getContent(); // return only the typing content for display
    } catch (Exception e) {
        e.printStackTrace();
        return "Error loading level.";
    }
}



    public void submitResult(PracticeLogDTO dto) {
        try {
            URL url = new URL(BASE_URL + "/logs");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("POST");
            conn.setDoOutput(true);
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setRequestProperty("Authorization", "Bearer " + jwtToken); // Add token

            String json = mapper.writeValueAsString(dto);
            try (OutputStream os = conn.getOutputStream()) {
                os.write(json.getBytes());
            }
            conn.getResponseCode(); // trigger
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

public List<LeaderboardEntryDTO> fetchTopPlayersByLevel(int levelId) {
    try {
        URL url = new URL(BASE_URL + "/logs/top/" + levelId);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("Authorization", "Bearer " + jwtToken);
        Scanner sc = new Scanner(conn.getInputStream());
        StringBuilder json = new StringBuilder();
        while (sc.hasNext()) json.append(sc.nextLine());

        LeaderboardEntryDTO[] arr = mapper.readValue(json.toString(), LeaderboardEntryDTO[].class);
        return Arrays.asList(arr);
    } catch (Exception e) {
        e.printStackTrace();
        return new ArrayList<>();
    }
}



public void saveProgress(UserProgressDTO dto) {
    try {
        System.out.println("📤 Submitting progress DTO: " + dto.getUserId() + ", Level " + dto.getLevelId());

        URL url = new URL(BASE_URL + "/progress");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setDoOutput(true);
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setRequestProperty("Authorization", "Bearer " + jwtToken);

        String json = mapper.writeValueAsString(dto);
        System.out.println("📦 JSON sent: " + json);

        try (OutputStream os = conn.getOutputStream()) {
            os.write(json.getBytes());
        }

        int responseCode = conn.getResponseCode();
        System.out.println("🧾 Response code from /progress: " + responseCode);

        if (responseCode >= 400) {
            Scanner sc = new Scanner(conn.getErrorStream());
            System.err.println("❌ Error response: " + sc.nextLine());
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}


public int getTargetWPM(int levelId) {
    try {
        URL url = new URL(BASE_URL + "/levels/" + levelId);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("Authorization", "Bearer " + jwtToken);
        conn.setRequestProperty("Accept", "application/json");

        Scanner sc = new Scanner(conn.getInputStream());
        StringBuilder json = new StringBuilder();
        while (sc.hasNext()) json.append(sc.nextLine());

        LevelDTO dto = mapper.readValue(json.toString(), LevelDTO.class);
        return dto.getTargetWpm(); // You must add getTargetWPM() in LevelDTO if not already
    } catch (Exception e) {
        e.printStackTrace();
        return 50; // default fallback
    }
}

public List<UserProgressDTO> getUserProgress(int userId) {
    try {
        URL url = new URL("http://localhost:8080/TypingGameWeb/api/progress/user/" + userId);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("Authorization", "Bearer " + jwtToken);

        Scanner sc = new Scanner(conn.getInputStream());
        String json = sc.useDelimiter("\\A").next();
        sc.close();

        ObjectMapper mapper = new ObjectMapper();
        UserProgressDTO[] arr = mapper.readValue(json, UserProgressDTO[].class);
        return Arrays.asList(arr);

    } catch (Exception e) {
        e.printStackTrace();
        return new ArrayList<>();
    }
}


public List<Integer> getAllLevelIds() {
    try {
        URL url = new URL("http://localhost:8080/TypingGameWeb/api/levels"); // GET all levels
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        Scanner sc = new Scanner(conn.getInputStream());
        String json = sc.useDelimiter("\\A").next();
        sc.close();

        ObjectMapper mapper = new ObjectMapper();
        LevelDTO[] levels = mapper.readValue(json, LevelDTO[].class);

        return Arrays.stream(levels)
                .map(LevelDTO::getLevelId)
                .sorted()
                .toList();
    } catch (Exception e) {
        e.printStackTrace();
        return new ArrayList<>();
    }
}


public LevelDTO fetchLevelById(int id) {
    try {
        URL url = new URL(BASE_URL + "/levels/" + id);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setRequestProperty("Authorization", "Bearer " + jwtToken);

        Scanner scanner = new Scanner(conn.getInputStream());
        String json = scanner.useDelimiter("\\A").next();
        scanner.close();

        return mapper.readValue(json, LevelDTO.class);
    } catch (Exception e) {
        e.printStackTrace();
        return new LevelDTO(); // empty fallback
    }
}

    
    public String authenticate(String email, String password) {
    try {
        URL url = new URL(BASE_URL + "/auth/login");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setDoOutput(true);
        conn.setRequestMethod("POST");
        
        // ✅ These headers are critical
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setRequestProperty("Accept", "application/json");

        String json = String.format("{\"email\":\"%s\",\"password\":\"%s\"}", email, password);
        System.out.println("Sending JSON to backend: " + json);

        try (OutputStream os = conn.getOutputStream()) {
            os.write(json.getBytes());
        }

        Scanner sc = new Scanner(conn.getInputStream());
        String response = sc.nextLine();
        return new ObjectMapper().readTree(response).get("token").asText();

    } catch (Exception e) {
        e.printStackTrace();
        return null;
    }
}

}
