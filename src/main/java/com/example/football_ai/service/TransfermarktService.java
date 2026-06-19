package com.example.football_ai.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class TransfermarktService {

    @Value("${rapidapi.transfermarkt.key}")
    private String apiKey;

    public String getPlayerImage(String playerName) {
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.set("x-rapidapi-key", apiKey);
        headers.set("x-rapidapi-host", "transfermarkt-football-data-api.p.rapidapi.com");
        headers.set("Content-Type", "application/json");
        HttpEntity<String> entity = new HttpEntity<>(headers);

        try {
            String searchName = playerName != null && playerName.contains(".")
                    ? playerName.substring(playerName.indexOf(".") + 1).trim()
                    : playerName;

            String searchUrl = "https://transfermarkt-football-data-api.p.rapidapi.com/api/v1/players/search?query=" + searchName;
            ResponseEntity<String> searchResponse = restTemplate.exchange(searchUrl, HttpMethod.GET, entity, String.class);

            ObjectMapper mapper = new ObjectMapper();
            JsonNode root = mapper.readTree(searchResponse.getBody());
            JsonNode dataNode = root.path("data");

            if (!dataNode.isEmpty() && dataNode.isArray()) {
                String playerId = dataNode.get(0).path("id").asText();

                String profileUrl = "https://transfermarkt-football-data-api.p.rapidapi.com/api/v1/players/profile?id=" + playerId;
                ResponseEntity<String> profileResponse = restTemplate.exchange(profileUrl, HttpMethod.GET, entity, String.class);

                JsonNode profileRoot = mapper.readTree(profileResponse.getBody());
                return profileRoot.path("data").path("image").asText();
            }

            return null;

        } catch (Exception e) {
            System.err.println("Lỗi lấy ảnh: " + e.getMessage());
            return null;
        }
    }
}