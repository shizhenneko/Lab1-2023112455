package lab1.service;

import lab1.graph.DirectedGraph;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.StringJoiner;

public class BridgeWordService {
    public List<String> findBridgeWords(DirectedGraph graph, String word1, String word2) {
        if (graph == null) {
            return List.of();
        }

        String source = normalize(word1);
        String target = normalize(word2);
        if (!graph.containsWord(source) || !graph.containsWord(target)) {
            return List.of();
        }

        Set<String> markedWords = new LinkedHashSet<>(graph.getOutgoing(source).keySet());
        List<String> result = new ArrayList<>();
        for (String candidate : graph.getWords()) {
            if (markedWords.contains(candidate) && graph.getWeight(candidate, target) > 0) {
                result.add(candidate);
            }
        }
        return result;
    }

    public String queryBridgeWords(DirectedGraph graph, String word1, String word2) {
        String source = normalize(word1);
        String target = normalize(word2);

        boolean hasSource = graph != null && graph.containsWord(source);
        boolean hasTarget = graph != null && graph.containsWord(target);
        if (!hasSource && !hasTarget) {
            return "No \"" + source + "\" and \"" + target + "\" in the graph!";
        }
        if (!hasSource) {
            return "No \"" + source + "\" in the graph!";
        }
        if (!hasTarget) {
            return "No \"" + target + "\" in the graph!";
        }

        List<String> bridgeWords = findBridgeWords(graph, source, target);
        if (bridgeWords.isEmpty()) {
            return "No bridge words from \"" + source + "\" to \"" + target + "\"!";
        }
        if (bridgeWords.size() == 1) {
            return "The bridge words from \"" + source + "\" to \"" + target + "\" is: \"" + bridgeWords.getFirst() + "\".";
        }
        return "The bridge words from \"" + source + "\" to \"" + target + "\" are: " + joinWords(bridgeWords) + ".";
    }

    private String joinWords(List<String> words) {
        if (words.size() == 2) {
            return "\"" + words.get(0) + "\" and \"" + words.get(1) + "\"";
        }

        StringJoiner joiner = new StringJoiner(", ");
        for (int index = 0; index < words.size() - 1; index++) {
            joiner.add("\"" + words.get(index) + "\"");
        }
        return joiner + ", and \"" + words.get(words.size() - 1) + "\"";
    }

    private String normalize(String word) {
        return word == null ? "" : word.toLowerCase(Locale.ROOT);
    }
}
