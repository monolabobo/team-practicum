package com.example.demo.ai;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.Map;

@Component
public class LlmClient {
    private final ObjectMapper om = new ObjectMapper();
    private final HttpClient http = HttpClient.newHttpClient();
    private final String BASE_URL = System.getenv().getOrDefault(
            "LLM_BASE_URL", "http://localhost:11434");
    private final String API_KEY = System.getenv().getOrDefault("LLM_API_KEY", "dummy");

    public String chat(String system, String user) throws Exception {
        Map<String, Object> body = Map.of(
                "model", "mock-llm",
                "messages", List.of(
                        Map.of("role", "system", "content", system),
                        Map.of("role", "user", "content", user)
                ),
                "temperature", 0.2
        );
        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/v1/chat/completions"))
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + API_KEY)
                .POST(HttpRequest.BodyPublishers.ofString(om.writeValueAsString(body)))
                .build();
        HttpResponse<String> resp = http.send(req, HttpResponse.BodyHandlers.ofString());
        JsonNode root = om.readTree(resp.body());
        return root.path("choices").path(0).path("message").path("content").asText();
    }
}