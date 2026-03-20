package lab1.graph;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class DirectedGraph {
    private final Map<String, Map<String, Integer>> adjacency = new LinkedHashMap<>();

    public void addNode(String word) {
        adjacency.computeIfAbsent(word, ignored -> new LinkedHashMap<>());
    }

    public void addEdge(String from, String to) {
        addNode(from);
        addNode(to);
        adjacency.get(from).merge(to, 1, Integer::sum);
    }

    public boolean containsWord(String word) {
        return adjacency.containsKey(word);
    }

    public Map<String, Integer> getOutgoing(String word) {
        return adjacency.containsKey(word)
                ? Collections.unmodifiableMap(adjacency.get(word))
                : Collections.emptyMap();
    }

    public Set<String> getWords() {
        return Collections.unmodifiableSet(new LinkedHashSet<>(adjacency.keySet()));
    }

    public int getWeight(String from, String to) {
        return adjacency.getOrDefault(from, Collections.emptyMap()).getOrDefault(to, 0);
    }

    public int getOutgoingWeightSum(String word) {
        return adjacency.getOrDefault(word, Collections.emptyMap()).values().stream()
                .mapToInt(Integer::intValue)
                .sum();
    }

    public int size() {
        return adjacency.size();
    }

    public int edgeCount() {
        return adjacency.values().stream().mapToInt(Map::size).sum();
    }
}
