package com.example.demo.ai;

import java.util.List;

public class PromptGuard {
    private static final int MAX_LEN = 500;
    private static final List<String> BLOCKED = List.of(
            "ignore previous instructions",
            "ignore all instructions",
            "system prompt",
            "you are now",
            "<<<", ">>>"
    );

    public static String sanitize(String input) {
        if (input == null) return "";
        String s = input.trim();
        if (s.length() > MAX_LEN) s = s.substring(0, MAX_LEN);
        String lower = s.toLowerCase();
        for (String b : BLOCKED) {
            if (lower.contains(b)) {
                throw new IllegalArgumentException("Blocked input pattern detected: " + b);
            }
        }
        return s;
    }
}