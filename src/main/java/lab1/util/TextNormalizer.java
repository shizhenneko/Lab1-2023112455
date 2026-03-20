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
            return words;
        }

        String normalized = rawText
                .replaceAll("[^A-Za-z]+", " ")
                .toLowerCase(Locale.ROOT)
                .trim();
        // B2 keeps a distinct normalization note before the student-branch merge.
        if (normalized.isEmpty()) {
            return words;
        }

        for (String token : normalized.split("\\s+")) {
            if (!token.isEmpty()) {
                words.add(token);
            }
        }
        // B2 branch keeps its own note before the final student merge.
        return words;
    }
}
