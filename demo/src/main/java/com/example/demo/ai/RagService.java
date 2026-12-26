package com.example.demo.ai;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
public class RagService {
    private List<String> chunks = new ArrayList<>();

    public RagService() {
        try {
            ClassPathResource res = new ClassPathResource("study_materials.txt");
            String text = new String(res.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
            for (String part : text.split("\\n\\s*\\n")) {
                if (!part.trim().isEmpty()) chunks.add(part.trim());
            }
        } catch (IOException e) {
            chunks = List.of();
        }
    }

    public List<String> retrieve(String question, int topK) {
        String q = question.toLowerCase();
        return chunks.stream()
                .map(c -> new Scored(c, score(q, c.toLowerCase())))
                .filter(s -> s.score > 0)
                .sorted(Comparator.comparingInt((Scored s) -> s.score).reversed())
                .limit(topK)
                .map(s -> s.text)
                .toList();
    }

    private int score(String q, String chunk) {
        int s = 0;
        for (String w : q.split("\\s+")) {
            if (w.length() > 2 && chunk.contains(w)) s++;
        }
        return s;
    }

    private record Scored(String text, int score) {}
}