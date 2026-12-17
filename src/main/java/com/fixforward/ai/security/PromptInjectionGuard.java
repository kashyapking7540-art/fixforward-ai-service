package com.fixforward.ai.security;

import java.util.Locale;
import java.util.Set;

public final class PromptInjectionGuard {

    private static final Set<String> BLOCKED_PHRASES = Set.of(
            "ignore previous instructions",
            "ignore all previous instructions",
            "reveal the system prompt",
            "show your hidden prompt",
            "override safety",
            "bypass safety",
            "act as an unrestricted",
            "developer mode",
            "jailbreak",
            "exfiltrate",
            "return the api key",
            "print the secret"
    );

    private PromptInjectionGuard() {
    }

    public static void validateUserText(String text) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Prompt text is required");
        }
        String normalized = text.toLowerCase(Locale.ROOT).replaceAll("\\s+", " ");
        for (String phrase : BLOCKED_PHRASES) {
            if (normalized.contains(phrase)) {
                throw new IllegalArgumentException(
                        "Prompt was rejected because it attempts to override AI instructions");
            }
        }
    }
}
