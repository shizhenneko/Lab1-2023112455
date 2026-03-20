package lab1.service;

import lab1.graph.DirectedGraph;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public class RandomWalkService {
    private final Random random;
    private final Path outputPath;

    public RandomWalkService(Random random, Path outputPath) {
        this.random = random;
        this.outputPath = outputPath;
    }

    public String walk(DirectedGraph graph) {
        if (graph == null || graph.size() == 0) {
            return "";
        }

        List<String> words = new ArrayList<>(graph.getWords());
        String current = words.get(random.nextInt(words.size()));
        List<String> visitedNodes = new ArrayList<>();
        Set<Edge> visitedEdges = new LinkedHashSet<>();
        visitedNodes.add(current);

        while (true) {
            Map<String, Integer> outgoing = graph.getOutgoing(current);
            if (outgoing.isEmpty()) {
                break;
            }

            List<String> candidates = new ArrayList<>(outgoing.keySet());
            String next = candidates.get(random.nextInt(candidates.size()));
            Edge edge = new Edge(current, next);
            if (visitedEdges.contains(edge)) {
                break;
            }
            visitedEdges.add(edge);
            visitedNodes.add(next);
            current = next;
        }

        String result = String.join(" ", visitedNodes);
        persist(result);
        return result;
    }

    private void persist(String content) {
        try {
            if (outputPath.getParent() != null) {
                Files.createDirectories(outputPath.getParent());
            }
            Files.writeString(outputPath, content);
        } catch (IOException exception) {
            throw new IllegalStateException("Failed to write random walk output.", exception);
        }
    }

    private record Edge(String from, String to) {
    }
}
