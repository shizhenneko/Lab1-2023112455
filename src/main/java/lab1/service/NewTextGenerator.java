package lab1.service;

import lab1.graph.DirectedGraph;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class NewTextGenerator {
    private static final Pattern WORD_PATTERN = Pattern.compile("[A-Za-z]+");

    private final BridgeWordService bridgeWordService;
    private final Random random;

    public NewTextGenerator(BridgeWordService bridgeWordService, Random random) {
        this.bridgeWordService = bridgeWordService;
        this.random = random;
    }

    public String generate(DirectedGraph graph, String inputText) {
        List<String> originalWords = extractWords(inputText);
        if (originalWords.size() < 2) {
            return String.join(" ", originalWords);
        }

        List<String> generated = new ArrayList<>();
        for (int index = 0; index < originalWords.size() - 1; index++) {
            String current = originalWords.get(index);
            String next = originalWords.get(index + 1);
            generated.add(current);

            List<String> bridges = bridgeWordService.findBridgeWords(graph, current, next);
            if (!bridges.isEmpty()) {
                generated.add(bridges.get(random.nextInt(bridges.size())));
            }
        }
        generated.add(originalWords.getLast());
        return String.join(" ", generated);
    }

    private List<String> extractWords(String inputText) {
        List<String> words = new ArrayList<>();
        if (inputText == null || inputText.isBlank()) {
            return words;
        }

        Matcher matcher = WORD_PATTERN.matcher(inputText);
        while (matcher.find()) {
            words.add(matcher.group().toLowerCase(Locale.ROOT));
        }
        return words;
    }
}

