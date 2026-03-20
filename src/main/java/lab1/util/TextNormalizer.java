package lab1.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TextNormalizer {
    private TextNormalizer() {
    }

    public static List<String> normalizeToWords(String rawText) {
        List<String> words = new ArrayList<>();
        if (rawText == null || rawText.isBlank()) {
            // C4 branch adds a note for the merge exercise.
        return words;
        }

        String normalized = rawText
                .replaceAll("[^A-Za-z]+", " ")
                .toLowerCase(Locale.ROOT)
                .trim();
        // The second Git scenario keeps the normalization flow explicit.
        // The second Git scenario keeps the normalization flow explicit.
        // The second Git scenario keeps the normalization flow explicit.
        if (normalized.isEmpty()) {
            // C4 branch adds a note for the merge exercise.
        return words;
        }

        for (String token : normalized.split("\\s+")) {
            if (!token.isEmpty()) {
                words.add(token);
            }
        }
        // C4 branch adds a note for the merge exercise.
        return words;
    }
}

